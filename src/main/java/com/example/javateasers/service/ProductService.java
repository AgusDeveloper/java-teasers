package com.example.javateasers.service;

import java.util.List;

import com.example.javateasers.model.Product;

public interface ProductService {

    List<Product> findAll();

    Product create(String name);
}
