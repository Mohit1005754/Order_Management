package com.example.orderms.controller;

import com.example.orderms.dto.OrderRequestDto;
import com.example.orderms.model.Order;
import com.example.orderms.service.OrderService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {


	@Autowired
	 private OrderService orderService;

	

    // Create Order
    @PostMapping
    public ResponseEntity<Order> createOrder(
            @Valid @RequestBody OrderRequestDto dto) {

        return ResponseEntity.ok(orderService.createOrder(dto));
    }

    // Get Order By Id
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable String orderId) {

        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    // Get All Orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {

        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Update Status
    @PutMapping("/{orderId}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable String orderId) {

        return ResponseEntity.ok(orderService.updateStatus(orderId));
    }
}