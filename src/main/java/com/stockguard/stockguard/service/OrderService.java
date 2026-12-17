package com.stockguard.stockguard.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stockguard.stockguard.dto.OrderRequest;
import com.stockguard.stockguard.entity.Customer;
import com.stockguard.stockguard.entity.Order;
import com.stockguard.stockguard.entity.Product;
import com.stockguard.stockguard.repository.CustomerRepository;
import com.stockguard.stockguard.repository.OrderRepository;
import com.stockguard.stockguard.repository.ProductRepository;

@Service
public class OrderService {

    private static final Set<String> VALID_STATUSES = Set.of("PLACED", "SHIPPED", "DELIVERED", "CANCELLED");

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    // Place a new order and safely deduct product stock
    @Transactional
    public Order placeOrder(OrderRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + request.getCustomerId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + request.getProductId()));

        if (product.getStockQuantity() < request.getQuantity()) {
            throw new RuntimeException(
                    "Insufficient stock for product '" + product.getName()
                    + "'. Available: " + product.getStockQuantity()
                    + ", Requested: " + request.getQuantity());
        }

        // Deduct stock from product inventory
        product.setStockQuantity(product.getStockQuantity() - request.getQuantity());
        productRepository.save(product);

        // Calculate total on the backend
        double totalAmount = product.getPrice() * request.getQuantity();

        Order order = new Order(
                customer,
                product,
                request.getQuantity(),
                totalAmount,
                "PLACED",
                LocalDateTime.now()
        );

        return orderRepository.save(order);
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get a single order by ID
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }

    // Update order status (e.g., SHIPPED, DELIVERED)
    @Transactional
    public Order updateOrderStatus(Long id, String newStatus) {
        Order order = getOrderById(id);
        String normalizedStatus = newStatus.trim().toUpperCase();

        if (!VALID_STATUSES.contains(normalizedStatus)) {
            throw new RuntimeException("Invalid status: " + newStatus + ". Allowed: PLACED, SHIPPED, DELIVERED, CANCELLED");
        }

        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException("Cannot update status of an already cancelled order");
        }

        if ("CANCELLED".equals(normalizedStatus)) {
            return cancelOrder(id);
        }

        order.setStatus(normalizedStatus);
        return orderRepository.save(order);
    }

    // Cancel an order and restore product stock
    @Transactional
    public Order cancelOrder(Long id) {
        Order order = getOrderById(id);

        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException("Order is already cancelled");
        }

        if ("DELIVERED".equals(order.getStatus())) {
            throw new RuntimeException("Delivered orders cannot be cancelled");
        }

        // Restore stock back to product inventory
        Product product = order.getProduct();
        product.setStockQuantity(product.getStockQuantity() + order.getQuantity());
        productRepository.save(product);

        order.setStatus("CANCELLED");
        return orderRepository.save(order);
    }
}