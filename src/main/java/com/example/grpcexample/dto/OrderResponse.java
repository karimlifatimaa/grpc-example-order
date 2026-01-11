package com.example.grpcexample.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
public class OrderResponse {
    private Long id;
    private String product;
    private Double price;
}
