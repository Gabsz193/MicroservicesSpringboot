package com.microservices.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * User Service Application
 * 
 * Microservice responsible for managing users.
 * Registers with Eureka Server for service discovery.
 * 
 * Port: 8083
 * Endpoints: /users
 */
@SpringBootApplication
@EnableDiscoveryClient
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("👤 User Service started successfully!");
        System.out.println("📍 Port: 8083");
        System.out.println("🔗 API: http://localhost:8083/users");
        System.out.println("==============================================\n");
    }
}
