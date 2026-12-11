package com.example.javateasers.api.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<ProductResponse>> findAll() {

        List<Product> products = productService.findAll();

        List<ProductResponse> response = products.stream()
                .map(ProductController::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/all-list")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Product>> findAllList() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Product product = productService.findByIdSQL(id);

        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Product with id " + id + " not found"));
        }

        return ResponseEntity.ok(toResponse(product));
    }

    @GetMapping("/search")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<?> searchByName(@RequestParam(required = true) String name) {

        if (name == null || name.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Controller -> Name cannot be null or empty"));
        }

        if (name.length() > 10) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Name must be at most 50 characters"));
        }

        if (!name.matches("^[\\p{L}\\p{N} .\\-]*$")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Name has invalid characters"));
        }

        List<Product> products = productService.searchByName(name);

        List<ProductResponse> response = products.stream()
                .map(ProductController::toResponse)
                .toList();

        if (response.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "No products found with the given name: " + name));
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) CreateProductRequest request) {
        if (request == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiError("request body must not be null"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(productService.create(request.getName())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        boolean deleted = productService.deleteById(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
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
