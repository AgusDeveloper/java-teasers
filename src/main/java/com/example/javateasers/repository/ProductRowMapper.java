package com.example.javateasers.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.example.javateasers.model.Product;

@Component
public class ProductRowMapper implements RowMapper<Product> {

    @Override
    public Product mapRow(ResultSet resultSet, int rowNum) throws SQLException {
        Long id = resultSet.getLong("id");
        OffsetDateTime createdAt = resultSet.getObject("created_at", OffsetDateTime.class);
        String name = resultSet.getString("name");

        return new Product(id, createdAt, name);
    }
}
