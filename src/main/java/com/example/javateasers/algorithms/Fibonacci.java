package com.example.javateasers.algorithms;

public final class Fibonacci {

    private Fibonacci() {
    }

    public static long fibonacci(int n) {
        if (n < 0 || n > 92) {
            throw new IllegalArgumentException("n must be between 0 and 92");
        }
        if (n < 2) {
            return n;
        }

        long previous = 0;
        long current = 1;
        for (int index = 2; index <= n; index++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }
}
