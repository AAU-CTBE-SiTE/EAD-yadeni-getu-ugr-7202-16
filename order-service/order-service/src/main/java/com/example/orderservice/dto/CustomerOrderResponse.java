package com.example.orderservice.dto;

import com.example.orderservice.entity.Order;
import java.util.List;

public record CustomerOrderResponse(
        Customer customer,
        List<Order> orders
) {
}