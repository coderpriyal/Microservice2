package com.example.OrderService.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {
    private Long id;
    private String productName;
    private int quantity;
    private String paymentStatus;



}
