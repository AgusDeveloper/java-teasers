package com.example.javateasers.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.javateasers.model.Product;
import com.example.javateasers.repository.ProductJdbcRepository;
import com.example.javateasers.repository.ProductRepository;
import com.example.javateasers.repository.ProductRepositoryCustom;

@Service
public class DefaultProductService implements ProductService {

    private final ProductRepository productRepository;
    private final ProductJdbcRepository productJdbcRepository;
    private final ProductRepositoryCustom productRepositoryCustom;

    public DefaultProductService(
            ProductRepository productRepository,
            ProductJdbcRepository productJdbcRepository,
            ProductRepositoryCustom productRepositoryCustom) {
        this.productRepository = productRepository;
        this.productJdbcRepository = productJdbcRepository;
        this.productRepositoryCustom = productRepositoryCustom;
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

    @Override
    public Product findById(long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new IllegalArgumentException("Product with id " + id + " not found");
        }
        return product;
    }

    @Override
    public Product findByIdSQL(long id) {
        Product product = productJdbcRepository.findByIdSQL(id);
        if (product == null) {
            throw new IllegalArgumentException("Product with id " + id + " not found");
        }
        return product;
    }

    @Override
    public List<Product> searchByName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        return productRepositoryCustom.searchByName(name.trim());
    }

    @Override
    public boolean deleteById(long id) {
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Product with id " + id + " not found");
        }
        productRepository.deleteById(id);
        return true;
    }

}
