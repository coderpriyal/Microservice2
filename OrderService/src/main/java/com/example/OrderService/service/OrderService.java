package com.example.OrderService.service;
import com.example.OrderService.client.PaymentFeignClient;
import com.example.OrderService.dto.OrderResponseDTO;
import com.example.OrderService.entity.Order;
import com.example.OrderService.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestTemplate restTemplate;
    private final WebClient webClient;
    private final PaymentFeignClient feignClient;

    public OrderService(OrderRepository repository, RestTemplate restTemplate, WebClient webClient, PaymentFeignClient feignClient) {
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.webClient = webClient;
        this.feignClient = feignClient;
    }

    public Order createOrder(Order order) {
        return repository.save(order);
    }

    // Using RestTemplate
    public OrderResponseDTO getOrderWithPaymentRestTemplate(Long orderId) {
        Order order = repository.findById(orderId).orElseThrow();
        String url = "http://localhost:8082/payments/" + orderId;
        String paymentStatus = restTemplate.getForObject(url, OrderResponseDTO.class).getPaymentStatus();
        return OrderResponseDTO.builder()
                .id(order.getId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .paymentStatus(paymentStatus)
                .build();
    }

    // Using WebClient
    public OrderResponseDTO getOrderWithPaymentWebClient(Long orderId) {
        Order order = repository.findById(orderId).orElseThrow();
        String paymentStatus = webClient.get()
                .uri("/payments/" + orderId)
                .retrieve()
                .bodyToMono(OrderResponseDTO.class)
                .block()
                .getPaymentStatus();
        return OrderResponseDTO.builder()
                .id(order.getId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .paymentStatus(paymentStatus)
                .build();
    }

    // Using Feign
    public OrderResponseDTO getOrderWithPaymentFeign(Long orderId) {
        Order order = repository.findById(orderId).orElseThrow();
        OrderResponseDTO payment = feignClient.getPayment(orderId);
        return OrderResponseDTO.builder()
                .id(order.getId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .paymentStatus(payment.getPaymentStatus())
                .build();
    }
}
