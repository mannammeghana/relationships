
package com.example.ecommerce_system.service;

import com.example.ecommerce_system.model.Customer;
import com.example.ecommerce_system.model.Order;
import com.example.ecommerce_system.model.Product;
import com.example.ecommerce_system.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, CustomerService customerService, ProductService productService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.productService = productService;
    }

    // Create a new order for a given customerId and productIds
    public Order createOrder(Long customerId, List<Long> productIds) {
        Optional<Customer> customerOpt = customerService.getCustomerById(customerId);
        if (customerOpt.isEmpty()) {
            throw new RuntimeException("Customer not found");
        }

        List<Product> products = productIds.stream()
                .map(id -> productService.getProductById(id)
                        .orElseThrow(() -> new RuntimeException("Product not found: " + id)))
                .collect(Collectors.toList());

        Order order = new Order();
        order.setCustomer(customerOpt.get());
        order.setProducts(products);
        order.setOrderDate(LocalDateTime.now());

        return orderRepository.save(order);
    }

    // Get order by id
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // Get orders by customer
    public List<Order> getOrdersByCustomer(Customer customer) {
        return orderRepository.findByCustomer(customer);
    }
}
