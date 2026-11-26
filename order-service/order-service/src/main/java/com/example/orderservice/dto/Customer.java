package com.example.orderservice.dto;

public record Customer(
        Long id,
        String name,
        String email
) {
}