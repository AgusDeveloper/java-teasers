package com.example.javateasers;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.javateasers.algorithms.Palyndrome;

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
}
