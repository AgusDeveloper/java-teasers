package com.example.javateasers.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FibonacciTest {

    @Test
    void calculatesBeginningOfSequence() {
        assertEquals(0, Fibonacci.fibonacci(0));
        assertEquals(1, Fibonacci.fibonacci(1));
        assertEquals(55, Fibonacci.fibonacci(10));
    }

    @Test
    void supportsLargestValueThatFitsInLong() {
        assertEquals(7_540_113_804_746_346_429L, Fibonacci.fibonacci(92));
    }

    @Test
    void rejectsNegativeAndOverflowingInputs() {
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.fibonacci(-1));
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.fibonacci(93));
    }
}
