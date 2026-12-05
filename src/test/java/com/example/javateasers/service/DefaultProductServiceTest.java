package com.example.javateasers.service;

import com.example.javateasers.model.Product;
import com.example.javateasers.repository.ProductJdbcRepository;
import com.example.javateasers.repository.ProductRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;

class DefaultProductServiceTest {

    private final ProductRepository productRepository = mock(ProductRepository.class);
    private final ProductJdbcRepository productJdbcRepository = mock(ProductJdbcRepository.class);
    private final ProductService productService =
            new DefaultProductService(productRepository, productJdbcRepository);

    @Test
    void trimsProductNameBeforeInserting() {
        when(productJdbcRepository.insert("Coffee")).thenReturn(new Product("Coffee"));

        Product actual = productService.create("  Coffee  ");

        assertEquals("Coffee", actual.getName());
        verify(productJdbcRepository).insert("Coffee");
    }

    @Test
    void rejectsBlankProductNameWithoutInserting() {
        assertThrows(IllegalArgumentException.class, () -> productService.create("  "));

        verify(productJdbcRepository, never()).insert("  ");
    }
}
