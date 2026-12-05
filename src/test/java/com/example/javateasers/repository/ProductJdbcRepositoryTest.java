package com.example.javateasers.repository;

import java.time.OffsetDateTime;

import com.example.javateasers.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.same;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProductJdbcRepositoryTest {

    private final JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
    private final ProductRowMapper rowMapper = new ProductRowMapper();
    private final ProductJdbcRepository repository = new ProductJdbcRepository(jdbcTemplate, rowMapper);

    @Test
    void insertsAndMapsTheReturnedProductRow() {
        Product expected = new Product(
                1L,
                OffsetDateTime.parse("2026-01-02T03:04:05Z"),
                "Coffee");
        when(jdbcTemplate.queryForObject(anyString(), same(rowMapper), eq("Coffee"))).thenReturn(expected);

        Product actual = repository.insert("Coffee");

        assertSame(expected, actual);
        verify(jdbcTemplate).queryForObject(
                argThat(sql -> sql.startsWith("INSERT INTO products")
                        && sql.contains("RETURNING id, created_at, name")),
                same(rowMapper),
                eq("Coffee"));
    }
}
