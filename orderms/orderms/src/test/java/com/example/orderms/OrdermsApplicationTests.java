package com.example.orderms.service;

import com.example.orderms.dto.OrderRequestDto;
import com.example.orderms.model.Order;
import com.example.orderms.model.OrderStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class OrderServiceTest {

    private final OrderService orderService = new OrderService();

    @Test
    public void testCreateOrder() {

        // Arrange
        OrderRequestDto dto = new OrderRequestDto();
        dto.setCustomerName("Mohit");
        dto.setAmount(5000.0);

        // Act
        Order order = orderService.createOrder(dto);

        // Assert
        Assertions.assertNotNull(order);
        Assertions.assertEquals("Mohit", order.getCustomerName());
        Assertions.assertEquals(5000.0, order.getAmount());
        Assertions.assertEquals(OrderStatus.NEW, order.getStatus());
    }
}
