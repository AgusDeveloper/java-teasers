package com.example.javateasers;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.javateasers.algorithms.BruteForce;
import com.example.javateasers.algorithms.BubbleSort;
import com.example.javateasers.algorithms.Fibonacci;
import com.example.javateasers.algorithms.Palyndrome;
import com.example.javateasers.algorithms.TwoPointer;

@SpringBootApplication
public class JavaTeasersApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaTeasersApplication.class, args);
        System.out.println("Java Teasers Application is running!");

        System.out.println("Fibonacci : " + String.valueOf(Fibonacci.fibonacci(10)));

        int[] numbers = {1, 3, 5, 2, 4};
        System.out.println("Maximum Index : " + String.valueOf(BruteForce.maximumIndex(numbers)));
        System.out.println("Maximum Value : " + String.valueOf(numbers[BruteForce.maximumIndex(numbers)]));

        //Palyndrome palyndrome = new Palyndrome();
        String testString = "racecar";
        boolean isPalyndrome = Palyndrome.isPalyndrome(testString);
        System.out.println("Is '" + testString + "' a palindrome? " + isPalyndrome);
        System.out.println("Is 'hello' a palindrome? " + Palyndrome.isPalyndrome("hello"));

        TwoPointer twoPointer = new TwoPointer();
        int[] arr = {1, 2, 3, 4, 5};
        int targetSum = 9;
        List<Integer> result = twoPointer.hasPairWithSum(arr, targetSum);
        if (!result.isEmpty()) {
            System.out.println("Pair found with sum " + targetSum + ": " + result);
        } else {
            System.out.println("No pair found with sum " + targetSum);
        }

        int[] unsortedArray = {1, 0, 1, 1, 0, 1, 0, 0, 1, 0};
        List<Integer> sortedList = BubbleSort.bubbleSort(unsortedArray);
        System.out.println("Sorted Array: " + sortedList);

    }
}
