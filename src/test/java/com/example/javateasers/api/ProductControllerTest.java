package com.example.javateasers.api;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.javateasers.api.controller.ProductController;
import com.example.javateasers.model.Product;
import com.example.javateasers.service.ProductService;

//Test class for ProductController, using MockMvc to test the API endpoints and Mockito to mock the ProductService.
@WebMvcTest(ProductController.class)
class ProductControllerTest {

    // MockMvc is used to perform HTTP requests and assert the responses.
    @Autowired
    private MockMvc mockMvc;

    // MockitoBean is used to create a mock instance of ProductService, which will be injected into the ProductController.
    @MockitoBean
    private ProductService productService;

    @Test
    void returnsProducts() throws Exception {
        when(productService.findAll()).thenReturn(List.of(
                new Product(1L, OffsetDateTime.parse("2026-01-02T03:04:05Z"), "Coffee")));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Coffee"));
    }

    @Test
    void returnsProductsList() throws Exception {
        String now = Instant.now()
                .truncatedTo(ChronoUnit.SECONDS)
                .toString();
        Product product1 = new Product(1L, OffsetDateTime.parse(now), "Tea");
        Product product2 = new Product(2L, OffsetDateTime.parse(now), "Coffee");

        when(productService.findAll()).thenReturn(List.of(product1, product2));

        mockMvc.perform(get("/api/products/all-list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Coffee"));

        verify(productService).findAll();

    }

    @Test
    void returnsProductByIdNotFound() throws Exception {

        Long productId = 1000L;
        when(productService.findByIdSQL(1000L)).thenReturn(null);

        System.out.println("status not found: " + status().isNotFound());
        System.out.println("status isBadRequest: " + status().isBadRequest());
        System.out.println("status isNoContent: " + status().isNoContent());
        System.out.println("status isCreated: " + status().isCreated());

        mockMvc.perform(get("/api/products/1000"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Product with id " + productId + " not found"))
                .andExpect(header().string(
                        HttpHeaders.CONTENT_TYPE,
                        MediaType.APPLICATION_JSON_VALUE));

        verify(productService).findByIdSQL(1000L);
    }

    @Test
    public void returnsProductById() throws Exception {

        String now = Instant.now()
                .truncatedTo(ChronoUnit.SECONDS)
                .toString();
        when(productService.findByIdSQL(2L)).thenReturn(
                new Product(2L, OffsetDateTime.parse(now), "Coffee"));

        mockMvc.perform(get("/api/products/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Coffee"));

        verify(productService).findByIdSQL(2L);

    }

    @Test
    void createsProduct() throws Exception {
        when(productService.create("Coffee")).thenReturn(
                new Product(1L, OffsetDateTime.parse("2026-01-02T03:04:05Z"), "Coffee"));

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {"name":"Coffee"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Coffee")
                );
    }

    @Test
    void rejectsBlankProductName() throws Exception {
        when(productService.create(" ")).thenThrow(new IllegalArgumentException("name must not be blank"));

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {"name":" "}
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsNullProductRequest() throws Exception {
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("null"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsMissingProductRequestBody() throws Exception {
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("request body must not be null"));
    }

    @Test
    void deletesProduct() throws Exception {
        when(productService.deleteById(2L)).thenReturn(true);

        mockMvc.perform(delete("/api/products/2"))
                .andExpect(status().isNoContent());

        verify(productService).deleteById(2L);
    }

    @Test
    void returnsNotFoundWhenDeletingMissingProduct() throws Exception {
        when(productService.deleteById(1000L)).thenReturn(false);

        mockMvc.perform(delete("/api/products/1000"))
                .andExpect(status().isNotFound());

        verify(productService).deleteById(1000L);
    }

}
