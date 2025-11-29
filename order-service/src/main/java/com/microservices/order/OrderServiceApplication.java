package com.microservices.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Order Service Application
 * 
 * Microservice responsible for managing orders.
 * Communicates with Product and User services using OpenFeign.
 * Registers with Eureka Server for service discovery.
 * 
 * Port: 8082
 * Endpoints: /orders
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("📦 Order Service started successfully!");
        System.out.println("📍 Port: 8082");
        System.out.println("🔗 API: http://localhost:8082/orders");
        System.out.println("==============================================\n");
    }
}
