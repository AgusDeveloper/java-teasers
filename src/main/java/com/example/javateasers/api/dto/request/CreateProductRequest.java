package com.example.javateasers.api.dto.request;

public class CreateProductRequest {

    private final String name;

    public CreateProductRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
