package com.example.javateasers.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.javateasers.model.Product;
import com.example.javateasers.repository.ProductJdbcRepository;
import com.example.javateasers.repository.ProductRepository;

@Service
public class DefaultProductService implements ProductService {

    private final ProductRepository productRepository;
    private final ProductJdbcRepository productJdbcRepository;

    public DefaultProductService(
            ProductRepository productRepository,
            ProductJdbcRepository productJdbcRepository) {
        this.productRepository = productRepository;
        this.productJdbcRepository = productJdbcRepository;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAllByOrderByIdAsc();
    }

    @Override
    public Product create(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }

        return productJdbcRepository.insert(name.trim());
    }
}
