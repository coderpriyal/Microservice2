package com.example.OrderService.controller;


import com.example.OrderService.dto.OrderResponseDTO;
import com.example.OrderService.entity.Order;
import com.example.OrderService.service.OrderService;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        return new ResponseEntity<>(service.createOrder(order), HttpStatus.CREATED);
    }

    @GetMapping("/rest/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderRest(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderWithPaymentRestTemplate(id));
    }

    @GetMapping("/web/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderWeb(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderWithPaymentWebClient(id));
    }

    @GetMapping("/feign/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderFeign(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderWithPaymentFeign(id));
    }
}