package com.example.javateasers.api.dto.request;

public class TwoPointerRequest {

    private int[] numbers;
    private int target;

    public TwoPointerRequest() {
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setNumbers(int[] numbers) {
        this.numbers = numbers;
    }

    public int getTarget() {
        return target;
    }

    public void setTarget(int target) {
        this.target = target;
    }
}
