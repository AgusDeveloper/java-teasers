package com.example.javateasers.api;

import java.time.OffsetDateTime;
import java.util.List;

import com.example.javateasers.api.controller.ProductController;
import com.example.javateasers.api.dto.response.ProductResponse;
import com.example.javateasers.model.Product;
import com.example.javateasers.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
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
                .andExpect(jsonPath("$.name").value("Coffee"));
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
}
