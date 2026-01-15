package com.venisri.cartservice.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.venisri.cartservice.clients.InventoryServiceReadClient;
import com.venisri.cartservice.clients.ProductClient;
import com.venisri.cartservice.enity.Cart;
import com.venisri.cartservice.enity.CartItem;
import com.venisri.cartservice.enity.CartItemId;
import com.venisri.cartservice.exceptions.CartItemNotFoundException;
import com.venisri.cartservice.exceptions.CartNotFoundException;
import com.venisri.cartservice.exceptions.ProductOutOfStockException;
import com.venisri.cartservice.repository.CartItemRepository;
import com.venisri.cartservice.repository.CartRepository;
import com.venisri.cartservice.response.CartItemResponse;
import com.venisri.cartservice.response.ProductResponse;

import jakarta.transaction.Transactional;

@Service
public class CartItemService {
  private CartItemRepository cartItemRepository;
  private CartRepository cartRepository;
  private ModelMapper modelMapper;
  private ProductClient productClient;
  private InventoryServiceReadClient inventoryServiceReadClient;
  @Autowired
  public CartItemService(CartItemRepository cartItemRepository,CartRepository cartRepository,ModelMapper modelMapper,ProductClient productClient,InventoryServiceReadClient inventoryServiceReadClient)
  {
	  this.cartItemRepository=cartItemRepository;
	  this.cartRepository=cartRepository;
	  this.modelMapper=modelMapper;
	  this.productClient=productClient;
	  this.inventoryServiceReadClient=inventoryServiceReadClient;
  }
  public Cart getCart(UUID cartId)
  {
	   Optional<Cart> cartOptional= cartRepository.findById(cartId);
	   return cartOptional.orElseThrow(()->new CartNotFoundException(cartId));
  }
  public CartItemResponse getCartItem(UUID cartId, UUID productId)
  {
	  Cart cart=getCart(cartId);
	 Optional<CartItem> cartItemOptional= cartItemRepository.findById(new CartItemId(cart,productId));
	 CartItem cartItem= cartItemOptional.orElseThrow(()->new CartItemNotFoundException(cartId,productId));
	CartItemResponse cartItemResponse = modelMapper.map(cartItem, CartItemResponse.class);
    ProductResponse productResponse=	productClient.getProductById(productId).getBody();
    cartItemResponse.setProductName(productResponse.getName());
    cartItemResponse.setProductDiscription(productResponse.getDescription());
    cartItemResponse.setProductDetails(productResponse.getDetails());
    cartItemResponse.setProductCategory(productResponse.getCategory());
    cartItemResponse.setProductPrice(productResponse.getPrice());
	 return cartItemResponse;
  }
  @Transactional
  public CartItem createCartItem(UUID cartId,UUID productId)
  {
	  Cart cart=getCart(cartId);
	  CartItemId cartItemId=new CartItemId(cart,productId);  
	  CartItem cartItem =new CartItem(cartItemId,1,LocalDateTime.now(),LocalDateTime.now());
	 return cartItemRepository.save(cartItem);
  }
  @Transactional
  public void removeCartItem(UUID cartId, UUID productId)
  {
	  Cart cart=getCart(cartId);
	  cartItemRepository.deleteById(new CartItemId(cart,productId));
	  return;
  }
  @Transactional
  public void increaseQuantityInCartItem(UUID cartId, UUID productId)
  {
	  
	  Cart cart=getCart(cartId);
	Optional<CartItem> cartItemOptional=  cartItemRepository.findById(new CartItemId(cart,productId));
	CartItem cartItem=cartItemOptional.orElseThrow(()->new CartItemNotFoundException(cartId,productId));
	if(inventoryServiceReadClient.checkProductAvailability(productId).getBody())
	{
		cartItem.increaseQuantity();
	}
	throw new ProductOutOfStockException(productId);
  }
  @Transactional
  public void decreaseQuantityInCartItem(UUID cartId, UUID productId)
  {
	 Cart cart=getCart(cartId);
	Optional<CartItem> cartItemOptional=  cartItemRepository.findById(new CartItemId(cart,productId));
	CartItem cartItem=cartItemOptional.orElseThrow(()->new CartItemNotFoundException(cartId,productId));
	if(cartItem.getQuantity()-1==0)
	{
		removeCartItem(cartId, productId);
	}
	else
	{
	cartItem.decreaseQuantity();
	}
  }
}
