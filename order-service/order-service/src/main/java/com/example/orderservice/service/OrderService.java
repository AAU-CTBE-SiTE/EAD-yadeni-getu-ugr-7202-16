package com.example.orderservice.service;

import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.dto.Customer;
import com.example.orderservice.dto.CustomerOrderResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestClient restClient;

    public OrderService(
            OrderRepository orderRepository,
            RestClient restClient) {

        this.orderRepository = orderRepository;
        this.restClient = restClient;
    }

    // Create order
    public Order save(Order order) {
        return orderRepository.save(order);
    }

    // Get all orders
    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    // Get order by ID
    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    // Update order
    public Order update(Long id, Order order) {
        Order existing = getById(id);

        existing.setCustomerId(order.getCustomerId());
        existing.setProduct(order.getProduct());
        existing.setQuantity(order.getQuantity());

        return orderRepository.save(existing);
    }

    // Delete order
    public void delete(Long id) {
        orderRepository.deleteById(id);
    }

    // Get customer and their orders
    public CustomerOrderResponse getCustomerOrders(
            Long customerId) {

        // Call Customer Service using RestClient
        Customer customer = restClient.get()
                .uri("/api/customers/{id}", customerId)
                .retrieve()
                .body(Customer.class);

        // Get orders from H2
        List<Order> orders =
                orderRepository.findByCustomerId(customerId);

        // Combine both responses
        return new CustomerOrderResponse(customer, orders);
    }
}