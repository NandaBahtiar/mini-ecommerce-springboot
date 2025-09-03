package com.example.miniproject.productservice.dto;

import lombok.Data;
import java.util.Set;

@Data
public class ProductDto {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private Set<Long> categoryIds; // Menggunakan ID untuk request
    private Set<CategoryDto> categories; // Menggunakan DTO untuk response
}