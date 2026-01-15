package com.venisri.orderservice.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.venisri.orderservice.service.OrderService;

@RestController
public class OrderController {
   private OrderService orderService;
   @Autowired
   public OrderController(OrderService orderService)
   {
	   this.orderService=orderService;
   }
   @GetMapping("calculatePaymentAmount/{order-id}")
   public double calculatePaymentAmount(@PathVariable("order-id")UUID orderId)
   {
	   return orderService.calculatePaymentAmount(orderId);
   }
}
