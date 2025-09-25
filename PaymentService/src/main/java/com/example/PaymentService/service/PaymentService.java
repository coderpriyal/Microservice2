package com.example.PaymentService.service;

import com.example.PaymentService.entity.Payment;
import com.example.PaymentService.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class PaymentService {
    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment createPayment(Payment payment) {
        return repository.save(payment);
    }

    public Optional<Payment> getPaymentByOrderId(Long orderId) {
        return repository.findByOrderId(orderId);
    }
}