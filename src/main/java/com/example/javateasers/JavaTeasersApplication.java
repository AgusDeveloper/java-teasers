package com.example.javateasers;
import com.example.javateasers.algorithms.Fibonacci;
import com.example.javateasers.algorithms.BruteForce;
import com.example.javateasers.algorithms.Palyndrome;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaTeasersApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaTeasersApplication.class, args);
        System.out.println("Java Teasers Application is running!");
        
        Fibonacci fibonacci = new Fibonacci();
        System.out.println("Fibonacci : " + String.valueOf(fibonacci.fibonacci(10)));
        
        BruteForce bruteForce = new BruteForce();
        int[] numbers = {1, 3, 5, 2, 4};
        System.out.println("Maximum Index : " + String.valueOf(bruteForce.maximumIndex(numbers)));
        System.out.println("Maximum Value : " + String.valueOf(numbers[bruteForce.maximumIndex(numbers)]));
        
        Palyndrome palyndrome = new Palyndrome();
        String testString = "racecar"; 
        boolean isPalyndrome = palyndrome.isPalyndrome(testString);
        System.out.println("Is '" + testString + "' a palindrome? " + isPalyndrome);
        System.out.println("Is 'hello' a palindrome? " + palyndrome.isPalyndrome("hello"));

    }
}
