package com.example.javateasers.algorithms;

public class Palyndrome {
    
    public Palyndrome() {
    }

    public static boolean isPalyndrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }

}
