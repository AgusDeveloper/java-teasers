package com.example.javateasers.api.dto.request;

public class MaximumIndexRequest {

    private final int[] numbers;

    public MaximumIndexRequest(int[] numbers) {
        this.numbers = numbers;
    }

    public int[] getNumbers() {
        return numbers;
    }
}
