package com.example.javateasers.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.javateasers.model.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class ProductRepositoryCustomImpl implements ProductRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Product> searchByName(String name) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }

        List<Product> results = entityManager
                .createQuery("SELECT p FROM Product p WHERE p.name = :name", Product.class)
                .setParameter("name", name)
                .getResultList();

        if (results.isEmpty()) {
            throw new IllegalArgumentException("No products found with the given name: " + name);
        }

        return results;

    }

}
