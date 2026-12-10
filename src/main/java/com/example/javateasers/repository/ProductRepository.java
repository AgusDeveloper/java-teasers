package com.example.javateasers.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.javateasers.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findAllByOrderByIdAsc();

    Product findById(long id);

}
