package com.microservices.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * API Gateway Application
 * 
 * Single entry point for all microservices.
 * Routes requests to appropriate services using Spring Cloud Gateway.
 * Uses Eureka for service discovery and load balancing.
 * 
 * Port: 8080
 * Routes:
 * - /products/** → product-service
 * - /orders/** → order-service
 * - /users/** → user-service
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("🌐 API Gateway started successfully!");
        System.out.println("📍 Port: 8080");
        System.out.println("🔗 Gateway: http://localhost:8080");
        System.out.println("📋 Routes:");
        System.out.println("   - /products/** → product-service");
        System.out.println("   - /orders/** → order-service");
        System.out.println("   - /users/** → user-service");
        System.out.println("==============================================\n");
    }
}
