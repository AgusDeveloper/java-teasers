package com.example.javateasers.algorithms;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;

public class BubbleSort {

    public BubbleSort() {
    }

    public List<Integer> bubbleSort(int[] arr) {

        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        int n = arr.length;
        List<Integer> sortedList = new ArrayList<>();
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        sortedList = Arrays.stream(arr).boxed().toList();
        return sortedList;
    }
    
}
