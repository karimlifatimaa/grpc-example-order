package com.example.grpcexample.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String product;
    private Double price;

}
