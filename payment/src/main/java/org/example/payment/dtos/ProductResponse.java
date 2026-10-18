package org.example.payment.dtos;


import lombok.Data;

@Data
public class ProductResponse {


    private Long id;
    private String title;
    private double price;
    private String description;
}
