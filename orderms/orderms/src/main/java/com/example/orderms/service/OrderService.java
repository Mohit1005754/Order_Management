package com.example.orderms.service;

import com.example.orderms.dto.OrderRequestDto;
import com.example.orderms.exception.OrderNotFoundException;
import com.example.orderms.model.Order;
import com.example.orderms.model.OrderStatus;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OrderService {

    private final Map<String, Order> orderMap = new HashMap<>();
    private int counter = 1;

    // Create Order
    public Order createOrder(OrderRequestDto dto) {

      
    	 String orderId = String.valueOf(counter++);

        Order order = new Order(
                orderId,
                dto.getCustomerName(),
                dto.getAmount(),
                OrderStatus.NEW
        );

        orderMap.put(orderId, order);

        return order;
    }

    // Get Order By Id
    public Order getOrderById(String orderId) {

        Order order = orderMap.get(orderId);

        if (order == null) {
            throw new OrderNotFoundException("Order not found with id: " + orderId);
        }

        return order;
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return new ArrayList<>(orderMap.values());
    }

    // Update Status
    public Order updateStatus(String orderId) {

        Order order = getOrderById(orderId);

        if (order.getStatus() == OrderStatus.NEW) {
            order.setStatus(OrderStatus.PROCESSING);

        } else if (order.getStatus() == OrderStatus.PROCESSING) {
            order.setStatus(OrderStatus.COMPLETED);
        }

        return order;
    }
}