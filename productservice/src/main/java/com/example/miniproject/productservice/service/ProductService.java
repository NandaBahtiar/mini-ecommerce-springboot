package com.example.miniproject.productservice.service;

import com.example.miniproject.productservice.dto.CategoryDto;
import com.example.miniproject.productservice.dto.ProductDto;
import com.example.miniproject.productservice.entity.Category;
import com.example.miniproject.productservice.entity.Product;
import com.example.miniproject.productservice.repository.CategoryRepository;
import com.example.miniproject.productservice.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Transactional
    public ProductDto createProduct(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStock(productDto.getStock());

        if (productDto.getCategoryIds() != null && !productDto.getCategoryIds().isEmpty()) {
            Set<Category> categories = new HashSet<>(categoryRepository.findAllById(productDto.getCategoryIds()));
            product.setCategories(categories);
        }

        Product savedProduct = productRepository.save(product);
        return mapToDto(savedProduct);
    }

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));
        return mapToDto(product);
    }

    // Helper method untuk mapping Entity ke DTO
    private ProductDto mapToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());

        if (product.getCategories() != null) {
            Set<CategoryDto> categoryDtos = product.getCategories().stream().map(cat -> {
                CategoryDto catDto = new CategoryDto();
                catDto.setId(cat.getId());
                catDto.setName(cat.getName());
                return catDto;
            }).collect(Collectors.toSet());
            dto.setCategories(categoryDtos);
        }
        return dto;
    }
}