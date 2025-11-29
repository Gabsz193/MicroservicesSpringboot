package com.microservices.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Product Service Application
 * 
 * Microservice responsible for managing products.
 * Registers with Eureka Server for service discovery.
 * 
 * Port: 8081
 * Endpoints: /products
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("🛍️  Product Service started successfully!");
        System.out.println("📍 Port: 8081");
        System.out.println("🔗 API: http://localhost:8081/products");
        System.out.println("==============================================\n");
    }
}
