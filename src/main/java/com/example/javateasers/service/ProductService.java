package com.example.javateasers.service;

import java.util.List;

import com.example.javateasers.model.Product;

public interface ProductService {

    List<Product> findAll();

    Product create(String name);

    Product findById(long id);

    Product findByIdSQL(long id);

    List<Product> searchByName(String name);

    boolean deleteById(long id);

}
