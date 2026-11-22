package com.example.javateasers;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.javateasers.algorithms.Palyndrome;
import com.example.javateasers.algorithms.TwoPointer;
import java.util.List;

@SpringBootTest
class JavaTeasersApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test 
    public void testPalyndrome() {
        assert(Palyndrome.isPalyndrome("racecar"));
        assert(!Palyndrome.isPalyndrome("hello"));
    }

    @Test 
    public void testTwoPointer() {
        int[] arr = {1, 2, 3, 4, 5};
        TwoPointer twoPointer = new TwoPointer();
        List<Integer> result = twoPointer.hasPairWithSum(arr, 9);   
        assert(result.contains(4));
        assert(result.contains(5)); 
    }

    @Test 
    public void testTwoPointerNoPair() {
        int[] arr = {1, 2, 3, 4, 5};
        TwoPointer twoPointer = new TwoPointer();
        List<Integer> result = twoPointer.hasPairWithSum(arr, 10);   
        assert(result.isEmpty());
    }


}
