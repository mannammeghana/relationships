
package com.example.ecommerce_system.controller;

import com.example.ecommerce_system.model.Payment;
import com.example.ecommerce_system.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestParam Long orderId, @RequestParam Double amount) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.createPayment(orderId, amount));
    }
}
