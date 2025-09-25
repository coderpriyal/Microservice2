package com.example.PaymentService.controller;
import com.example.PaymentService.dto.PaymentDTO;
import com.example.PaymentService.entity.Payment;
import com.example.PaymentService.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestBody PaymentDTO dto) {
        Payment payment = Payment.builder()
                .orderId(dto.getOrderId())
                .status(dto.getStatus())
                .build();
        return new ResponseEntity<>(service.createPayment(payment), HttpStatus.CREATED);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<PaymentDTO> getPayment(@PathVariable Long orderId) {
        return service.getPaymentByOrderId(orderId)
                .map(payment -> ResponseEntity.ok(new PaymentDTO(payment.getOrderId(), payment.getStatus())))
                .orElseGet(() -> ResponseEntity.ok(new PaymentDTO(orderId, "NOT_FOUND")));
    }
}