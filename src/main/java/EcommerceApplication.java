package com.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the E-Commerce Application.
 *
 * Architecture:
 *   Tier 1 (Presentation) — Thymeleaf HTML templates + REST endpoints
 *   Tier 2 (Business)     — Service classes with business logic
 *   Tier 3 (Data)         — JPA Repositories + MySQL / H2 database
 */
@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("\n=================================================");
        System.out.println("  E-Commerce App Started!");
        System.out.println("  URL:        http://localhost:8080");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("  API Docs:   http://localhost:8080/api/products");
        System.out.println("=================================================\n");
    }
}
