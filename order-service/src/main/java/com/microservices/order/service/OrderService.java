package com.microservices.order.service;

import com.microservices.order.client.ProductClient;
import com.microservices.order.client.UserClient;
import com.microservices.order.dto.OrderResponseDTO;
import com.microservices.order.dto.ProductDTO;
import com.microservices.order.dto.UserDTO;
import com.microservices.order.model.Order;
import com.microservices.order.repository.OrderRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Order Service
 * 
 * Business logic for order management.
 * Demonstrates inter-service communication using Feign clients.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final UserClient userClient;

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll().stream()
                .map(this::buildOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<OrderResponseDTO> getOrderById(Long id) {
        log.info("Fetching order with id: {}", id);
        return orderRepository.findById(id)
                .map(this::buildOrderResponse);
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByUserId(Long userId) {
        log.info("Fetching orders for user id: {}", userId);
        return orderRepository.findByUserId(userId).stream()
                .map(this::buildOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponseDTO createOrder(Order order) {
        log.info("Creating new order for user: {} and product: {}",
                order.getUserId(), order.getProductId());

        try {
            // Verify user exists
            UserDTO user = userClient.getUserById(order.getUserId());
            log.info("User found: {}", user.getName());

            // Verify product exists and has sufficient stock
            ProductDTO product = productClient.getProductById(order.getProductId());
            log.info("Product found: {}", product.getName());

            if (product.getStock() < order.getQuantity()) {
                throw new IllegalArgumentException(
                        "Insufficient stock. Available: " + product.getStock());
            }

            // Calculate total price
            BigDecimal totalPrice = product.getPrice()
                    .multiply(BigDecimal.valueOf(order.getQuantity()));
            order.setTotalPrice(totalPrice);

            // Save order
            Order savedOrder = orderRepository.save(order);

            // Update product stock
            productClient.updateStock(order.getProductId(), -order.getQuantity());
            log.info("Stock updated for product: {}", product.getName());

            return buildOrderResponse(savedOrder);

        } catch (FeignException.NotFound e) {
            log.error("User or Product not found", e);
            throw new IllegalArgumentException("User or Product not found");
        } catch (FeignException e) {
            log.error("Error communicating with other services", e);
            throw new RuntimeException("Service communication error");
        }
    }

    @Transactional
    public Optional<OrderResponseDTO> updateOrderStatus(Long id, Order.OrderStatus status) {
        log.info("Updating order {} status to {}", id, status);
        return orderRepository.findById(id)
                .map(order -> {
                    // If cancelling, restore stock
                    if (status == Order.OrderStatus.CANCELLED &&
                            order.getStatus() != Order.OrderStatus.CANCELLED) {
                        try {
                            productClient.updateStock(order.getProductId(), order.getQuantity());
                            log.info("Stock restored for cancelled order");
                        } catch (FeignException e) {
                            log.error("Failed to restore stock", e);
                        }
                    }

                    order.setStatus(status);
                    Order updatedOrder = orderRepository.save(order);
                    return buildOrderResponse(updatedOrder);
                });
    }

    @Transactional
    public boolean deleteOrder(Long id) {
        log.info("Deleting order with id: {}", id);
        return orderRepository.findById(id)
                .map(order -> {
                    // Restore stock if order is not cancelled
                    if (order.getStatus() != Order.OrderStatus.CANCELLED) {
                        try {
                            productClient.updateStock(order.getProductId(), order.getQuantity());
                            log.info("Stock restored for deleted order");
                        } catch (FeignException e) {
                            log.error("Failed to restore stock", e);
                        }
                    }
                    orderRepository.delete(order);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Build enhanced order response with user and product details
     */
    private OrderResponseDTO buildOrderResponse(Order order) {
        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(order.getId());
        response.setUserId(order.getUserId());
        response.setProductId(order.getProductId());
        response.setQuantity(order.getQuantity());
        response.setTotalPrice(order.getTotalPrice());
        response.setStatus(order.getStatus());
        response.setCreatedAt(order.getCreatedAt());

        // Fetch user details
        try {
            UserDTO user = userClient.getUserById(order.getUserId());
            response.setUserName(user.getName());
            response.setUserEmail(user.getEmail());
        } catch (FeignException e) {
            log.warn("Could not fetch user details for order {}", order.getId());
            response.setUserName("Unknown");
            response.setUserEmail("Unknown");
        }

        // Fetch product details
        try {
            ProductDTO product = productClient.getProductById(order.getProductId());
            response.setProductName(product.getName());
            response.setProductPrice(product.getPrice());
        } catch (FeignException e) {
            log.warn("Could not fetch product details for order {}", order.getId());
            response.setProductName("Unknown");
            response.setProductPrice(BigDecimal.ZERO);
        }

        return response;
    }
}
