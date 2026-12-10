package com.example.javateasers.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.javateasers.model.Product;

@Repository
public class ProductJdbcRepository {

    private static final String INSERT_PRODUCT_SQL = """
            INSERT INTO products (name)
            VALUES (?)
            RETURNING id, created_at, name
            """;

    private final JdbcTemplate jdbcTemplate;
    private final ProductRowMapper productRowMapper;

    public ProductJdbcRepository(JdbcTemplate jdbcTemplate, ProductRowMapper productRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.productRowMapper = productRowMapper;
    }

    public Product insert(String name) {
        return jdbcTemplate.queryForObject(INSERT_PRODUCT_SQL, productRowMapper, name);
    }

    public Product findByIdSQL(long id) {
        String sql = "SELECT id, created_at, name FROM products WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, productRowMapper, id);
    }

}
