package com.example.javateasers.algorithms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoPointer {
    
    public TwoPointer() {
    }

    public List<Integer> hasPairWithSum(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return Arrays.asList(arr[left], arr[right]);
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new ArrayList<>();
    }

}
