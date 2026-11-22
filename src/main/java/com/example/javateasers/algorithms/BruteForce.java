package com.example.javateasers.algorithms;

public final class BruteForce {

    private BruteForce() {
    }

    public static int maximumIndex(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("numbers must not be null or empty");
        }

        int maximumIndex = 0;
        for (int index = 1; index < numbers.length; index++) {
            if (numbers[index] > numbers[maximumIndex]) {
                maximumIndex = index;
            }
        }
        return maximumIndex;
    }
}
