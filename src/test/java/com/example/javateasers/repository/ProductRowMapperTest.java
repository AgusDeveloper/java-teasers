package com.example.javateasers.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.javateasers.model.Product;

class ProductRowMapperTest {

    private final ProductRowMapper rowMapper = new ProductRowMapper();

    @Test
    void mapsProductColumns() throws SQLException {
        ResultSet resultSet = mock(ResultSet.class);
        OffsetDateTime createdAt = OffsetDateTime.parse("2026-01-02T03:04:05Z");
        when(resultSet.getLong("id")).thenReturn(1L);
        when(resultSet.getObject("created_at", OffsetDateTime.class)).thenReturn(createdAt);
        when(resultSet.getString("name")).thenReturn("Coffee");

        Product product = rowMapper.mapRow(resultSet, 0);

        assertEquals(1L, product.getId());
        assertEquals(createdAt, product.getCreatedAt());
        assertEquals("Coffee", product.getName());
    }

}
