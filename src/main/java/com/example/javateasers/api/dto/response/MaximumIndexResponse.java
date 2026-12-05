package com.example.javateasers.api.dto.response;

public class MaximumIndexResponse {

    private final int index;
    private final int maximum;

    public MaximumIndexResponse(int index, int maximum) {
        this.index = index;
        this.maximum = maximum;
    }

    public int getIndex() {
        return index;
    }

    public int getMaximum() {
        return maximum;
    }
}
