package com.example.javateasers.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BruteForceTest {

    @Test
    void returnsIndexOfMaximumValue() {
        assertEquals(6, BruteForce.maximumIndex(new int[]{2, 4, 6, 3, 5, 7, 9, 1, 8}));
    }

    @Test
    void returnsFirstIndexWhenMaximumIsRepeated() {
        assertEquals(1, BruteForce.maximumIndex(new int[]{-3, 5, 2, 5}));
    }

    @Test
    void acceptsSingleValue() {
        assertEquals(0, BruteForce.maximumIndex(new int[]{-8}));
    }

    @Test
    void rejectsNullOrEmptyInput() {
        assertThrows(IllegalArgumentException.class, () -> BruteForce.maximumIndex(null));
        assertThrows(IllegalArgumentException.class, () -> BruteForce.maximumIndex(new int[0]));
    }
}
