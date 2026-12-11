package com.example.javateasers.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.javateasers.model.Product;
import com.example.javateasers.repository.ProductJdbcRepository;
import com.example.javateasers.repository.ProductRepository;
import com.example.javateasers.repository.ProductRepositoryCustom;

class DefaultProductServiceTest {

    private final ProductRepository productRepository = mock(ProductRepository.class);
    private final ProductJdbcRepository productJdbcRepository = mock(ProductJdbcRepository.class);
    private final ProductRepositoryCustom productRepositoryCustom = mock(ProductRepositoryCustom.class);
    private final ProductService productService
            = new DefaultProductService(productRepository, productJdbcRepository, productRepositoryCustom);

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

    @Test
    void rejectsNullProductNameWithoutInserting() {
        assertThrows(IllegalArgumentException.class, () -> productService.create(null));

        verify(productJdbcRepository, never()).insert(null);
    }

    @Test
    void rejectsNonExistingProductId() {
        long nonExistingId = 999L;
        when(productRepository.existsById(nonExistingId)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> productService.findById(nonExistingId));

    }

    @Test
    void deleteByIdThrowsExceptionForNonExistingProduct() {
        long nonExistingId = 999L;
        when(productRepository.existsById(nonExistingId)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> productService.deleteById(nonExistingId));
    }

    @Test
    void deleteByIdDeletesExistingProduct() {
        long existingId = 1L;
        when(productRepository.existsById(existingId)).thenReturn(true);
        assertEquals(true, productService.deleteById(existingId));
        verify(productRepository).deleteById(existingId);

    }

}
