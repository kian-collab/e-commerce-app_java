package com.ecommerce.controller;

import com.ecommerce.model.*;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * PRESENTATION TIER — Web MVC Controller (returns HTML pages via Thymeleaf)
 * These routes serve browser pages, not JSON APIs.
 */
@Controller
@RequiredArgsConstructor
public class WebController {

    private final ProductService productService;
    private final OrderService orderService;
    private final UserService userService;
    private final CategoryRepository categoryRepository;

    // ---- HOME PAGE ----
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("featuredCount", productService.getAllProducts().size());
        return "index";   // → templates/index.html
    }

    // ---- PRODUCT LIST ----
    @GetMapping("/products")
    public String products(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long category,
            Model model) {

        List<Product> products;
        if (search != null && !search.isBlank()) {
            products = productService.searchProducts(search);
            model.addAttribute("searchQuery", search);
        } else if (category != null) {
            products = productService.getProductsByCategory(category);
        } else {
            products = productService.getAllProducts();
        }

        model.addAttribute("products", products);
        model.addAttribute("categories", categoryRepository.findAll());
        return "products";   // → templates/products.html
    }

    // ---- PRODUCT DETAIL ----
    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        model.addAttribute("product", product);
        return "product-detail";   // → templates/product-detail.html
    }

    // ---- ORDERS PAGE ----
    @GetMapping("/orders")
    public String orders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders";
    }

    // ---- USERS PAGE ----
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    // ---- HEALTH CHECK ----
    @GetMapping("/health")
    @ResponseBody
    public String health() {
        return "{\"status\": \"UP\", \"app\": \"ecommerce-app\"}";
    }
}

