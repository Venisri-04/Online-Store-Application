package com.venisri.cartservice.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venisri.cartservice.clients.InventoryServiceReadClient;
import com.venisri.cartservice.clients.ProductClient;
import com.venisri.core.dto.ProductSnapshotDto;
import com.venisri.core.enums.PaymentMode;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.transaction.Transactional;

import com.venisri.cartservice.enity.Cart;
import com.venisri.cartservice.enity.CartItem;
import com.venisri.cartservice.enums.CartStatus;
import com.venisri.cartservice.exceptions.CartNotFoundException;
import com.venisri.cartservice.exceptions.ProductOutOfStockException;
import com.venisri.cartservice.repository.CartRepository;
import com.venisri.cartservice.response.CartItemResponse;
import com.venisri.cartservice.response.CartResponse;
import com.venisri.core.commands.CreateOrderCommand;
import com.venisri.cartservice.response.ProductResponse;

import lombok.extern.slf4j.Slf4j;




@Slf4j
@Service
public class CartService {
	
   private CartRepository cartRepository;
   private CartItemService cartItemService;
   private ModelMapper modelMapper;
   private ProductClient productClient;
   private CommandGateway commandGateway;
   private InventoryServiceReadClient inventoryServiceReadClient;
   @Autowired
   public CartService (CartRepository cartRepository,CartItemService cartItemService,ModelMapper modelMapper,ProductClient productClient,CommandGateway commandGateway,InventoryServiceReadClient inventoryServiceReadClient)
   {
	   this.cartRepository=cartRepository;
	   this.cartItemService=cartItemService;
	   this.modelMapper=modelMapper;
	   this.productClient=productClient;
	   this.commandGateway=commandGateway;
	   this.inventoryServiceReadClient=inventoryServiceReadClient;
   }
   public Cart getCart(UUID cartId)
   {
	   Optional<Cart> cartOptional= cartRepository.findById(cartId);
	   return cartOptional.orElseThrow(()->new CartNotFoundException(cartId));
   }
   public CartResponse getCartResponse(UUID cartId)
   {
	 Cart cart=getCart(cartId);
	 CartResponse cartResponse= modelMapper.map(cart,CartResponse.class);
	 List<UUID> productIds=cart.getCartItems().stream().map(c->c.getCartItemId().getProductId()).toList();
	 Map<UUID,ProductResponse> productsByIds= productClient.getProductsByIds(productIds).getBody();
	 List<CartItemResponse> cartItemResponses=cart.getCartItems().stream().map(c->{
		CartItemResponse cr= modelMapper.map(c,CartItemResponse.class);
		cr.setProductId(c.getProductId());
		cr.setProductName(productsByIds.get(c.getProductId()).getName());
		cr.setProductDiscription(productsByIds.get(c.getProductId()).getDescription());
		cr.setProductDetails(productsByIds.get(c.getProductId()).getDetails());
		cr.setProductCategory(productsByIds.get(c.getProductId()).getCategory());
		cr.setProductPrice(productsByIds.get(c.getProductId()).getPrice());
		return cr;
	 }).toList();
	 cartResponse.setCartItemResponses(cartItemResponses);
	 return cartResponse;
	 
   }
   public void addProductToCart(UUID userId,UUID productId)
   {
	   if(!inventoryServiceReadClient.checkProductAvailability(productId).getBody())
	   {
		   throw new ProductOutOfStockException(productId);
	   }
	   Optional<UUID> cartIdOptional=cartRepository.getCartId(userId);
	   UUID cartId; 
	   if(cartIdOptional.isEmpty())
	   {
         cartId= createCart(userId);
	   }
	   else
	   {
		   cartId=cartIdOptional.get();
	   }
	   addCartItemToCart(cartId,productId);
   }
   @Transactional
   public UUID createCart(UUID userId)
   {
	  Cart cart= new Cart(UUID.randomUUID(),userId,LocalDateTime.now(),LocalDateTime.now());
      Cart savedCart=cartRepository.save(cart);
      return savedCart.getId();
   }
   @Transactional
   public void addCartItemToCart(UUID cartId,UUID productId) 
   {
	   
	   Cart cart=getCart(cartId);
	   CartItem cartItem=cartItemService.createCartItem(cartId, productId);
	  cart.addCartItem(cartItem);
   }
   public void checkOutCart(UUID cartId,PaymentMode paymentMode)
   {
	   Cart cart=getCart(cartId);
	   if(cart.getCartItems().size()==0)
	   {
	   throw new IllegalStateException("Cart is Empty. Add any products");
	   }
	   UUID orderId=UUID.randomUUID();
	   List<ProductSnapshotDto> productSnapshots=cartItemToProductSnapshot(cart.getCartItems());
	   commandGateway.sendAndWait(new CreateOrderCommand(orderId, cart.getUserId(),paymentMode, productSnapshots));
	  // cart.setCartStatus(CartStatus.CHECKED_OUT);
	   return;
   }
   public List<ProductSnapshotDto> cartItemToProductSnapshot(List<CartItem> cartItems)
   {
	   List<ProductSnapshotDto> productSnapshotDtos=new ArrayList<>();
		 List<UUID> productIds=cartItems.stream().map(c->c.getCartItemId().getProductId()).toList();
		 Map<UUID,ProductResponse> productsByIds= productClient.getProductsByIds(productIds).getBody();
	   for(CartItem cartItem:cartItems)
	   {
		   ProductSnapshotDto productSnapshotDto=new ProductSnapshotDto();
	     UUID productId=cartItem.getProductId();
	     ProductResponse productResponse= productsByIds.get(productId);
	     productSnapshotDto.setProductId(productId);
	     productSnapshotDto.setProductName(productResponse.getName());
	     productSnapshotDto.setProductDescription(productResponse.getDescription());
	     productSnapshotDto.setProductDetails(productResponse.getDetails());
	     productSnapshotDto.setPrice(productResponse.getPrice());
	     productSnapshotDto.setQuantity(cartItem.getQuantity());
	     productSnapshotDtos.add(productSnapshotDto);
	   }
	   return productSnapshotDtos;
   }
   public double getCalculatedAmount(UUID cartId) {
	 Cart cart=cartRepository.findById(cartId).orElseThrow(()->new CartNotFoundException(cartId));
	 List<UUID> productIds=cart.getCartItems().stream().map(c->c.getCartItemId().getProductId()).toList();
	 Map<UUID,Double> priceByProductIds=productClient.getPriceByIds(productIds).getBody();
	double amount= cart.getCartItems().stream().map(cartItem-> priceByProductIds.get(cartItem.getProductId())*cartItem.getQuantity()).mapToDouble(d->d).sum();
	return amount;
   }

}
