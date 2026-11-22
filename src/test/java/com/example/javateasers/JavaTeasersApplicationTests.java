package com.example.javateasers;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.javateasers.algorithms.Palyndrome;
import com.example.javateasers.algorithms.TwoPointer;
import com.example.javateasers.algorithms.BubbleSort;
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

    @Test 
    public void testBubbleSort() {
        int[] unsortedArray = {5, 2, 9, 1, 5, 6};
        BubbleSort bubbleSort = new BubbleSort();
        List<Integer> sortedList = bubbleSort.bubbleSort(unsortedArray);    
        assert(sortedList.equals(List.of(1, 2, 5, 5, 6, 9)));
    }

    @Test
    public void testBubbleSortEmptyArray() {
        int[] emptyArray = {};
        BubbleSort bubbleSort = new BubbleSort();
        try {
            bubbleSort.bubbleSort(emptyArray);
            assert(false); // Should not reach here
        } catch (IllegalArgumentException e) {
            assert(e.getMessage().equals("Array must not be null or empty"));
        }
    }

    @Test 
    public void testBubbleSortNullArray() {
        int[] nullArray = null;
        BubbleSort bubbleSort = new BubbleSort();
        try {
            bubbleSort.bubbleSort(nullArray);
            assert(false); // Should not reach here
        } catch (IllegalArgumentException e) {
            assert(e.getMessage().equals("Array must not be null or empty"));
        }
    }

    @Test 
    public void testBubbleSortSingleElement() {
        int[] singleElementArray = {42};
        BubbleSort bubbleSort = new BubbleSort();
        List<Integer> sortedList = bubbleSort.bubbleSort(singleElementArray);    
        assert(sortedList.equals(List.of(42)));
    }

    @Test 
    public void testBubbleSortAlreadySorted() {
        int[] sortedArray = {1, 0, 0, 1, 1};
        BubbleSort bubbleSort = new BubbleSort();
        List<Integer> sortedList = bubbleSort.bubbleSort(sortedArray);    
        assert(sortedList.equals(List.of(0, 0, 1, 1, 1)));
    }


}
