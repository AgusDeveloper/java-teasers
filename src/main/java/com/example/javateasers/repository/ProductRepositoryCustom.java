package com.example.javateasers.repository;

import java.util.List;

import com.example.javateasers.model.Product;

public interface ProductRepositoryCustom {

    List<Product> searchByName(String name);

}
