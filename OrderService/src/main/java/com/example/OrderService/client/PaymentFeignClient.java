package com.example.OrderService.client;

import com.example.OrderService.dto.OrderResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "payment-service", url = "http://localhost:8082")
public interface PaymentFeignClient {
    @GetMapping("/payments/{orderId}")
    OrderResponseDTO getPayment(@PathVariable Long orderId);
}
