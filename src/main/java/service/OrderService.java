package com.ecommerce.service;

import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * BUSINESS TIER — Order Service
 * Handles order creation, status updates, and retrieval.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ProductService productService;

    /**
     * Place a new order.
     * @param userId  the customer placing the order
     * @param items   map of productId → quantity
     */
    public Order placeOrder(Long userId, Map<Long, Integer> items) {
        log.info("Placing order for user id: {}", userId);

        // 1. Validate user exists
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        // 2. Build order items and calculate total
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : items.entrySet()) {
            Long productId = entry.getKey();
            Integer quantity = entry.getValue();

            Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

            if (product.getStockQuantity() < quantity) {
                throw new RuntimeException("Not enough stock for: " + product.getName());
            }

            OrderItem item = OrderItem.builder()
                .product(product)
                .quantity(quantity)
                .unitPrice(product.getPrice())
                .build();

            orderItems.add(item);
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(quantity)));

            // Reduce stock
            productService.reduceStock(productId, quantity);
        }

        // 3. Create and save order
        Order order = Order.builder()
            .user(user)
            .totalAmount(total)
            .status(Order.Status.PENDING)
            .build();

        Order savedOrder = orderRepository.save(order);

        // 4. Link order items to order
        for (OrderItem item : orderItems) {
            item.setOrder(savedOrder);
        }
        savedOrder.setItems(orderItems);
        orderRepository.save(savedOrder);

        log.info("Order {} placed successfully. Total: ₹{}", savedOrder.getId(), total);
        return savedOrder;
    }

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order updateOrderStatus(Long orderId, Order.Status newStatus) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
        order.setStatus(newStatus);
        log.info("Order {} status updated to {}", orderId, newStatus);
        return orderRepository.save(order);
    }
}

