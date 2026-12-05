package com.example.javateasers.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.javateasers.api.dto.request.CreateProductRequest;
import com.example.javateasers.api.dto.response.ApiError;
import com.example.javateasers.api.dto.response.ProductResponse;
import com.example.javateasers.model.Product;
import com.example.javateasers.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> findAll() {
        return productService.findAll().stream()
                .map(ProductController::toResponse)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@RequestBody CreateProductRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("request body must not be null");
        }

        return toResponse(productService.create(request.getName()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleInvalidProduct(IllegalArgumentException exception) {
        return new ApiError(exception.getMessage());
    }

    //To response method to convert Product to ProductResponse
    private static ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getCreatedAt(), product.getName());
    }
}
