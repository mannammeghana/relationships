package com.example.ecommerce_system.service;

import com.example.ecommerce_system.model.Order;
import com.example.ecommerce_system.model.Payment;
import com.example.ecommerce_system.repository.OrderRepository;
import com.example.ecommerce_system.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    // Create payment for a given order
    public Payment createPayment(Long orderId, Double amount) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            throw new RuntimeException("Order not found");
        }

        Payment payment = new Payment();
        payment.setOrder(orderOpt.get());
        payment.setAmount(amount);
        payment.setStatus("COMPLETED");
        payment.setPaymentDate(LocalDateTime.now());

        // Link payment to order
        Order order = orderOpt.get();
        order.setPayment(payment);

        return paymentRepository.save(payment);
    }
}
