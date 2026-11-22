package com.example.javateasers.api.controller;

import com.example.javateasers.algorithms.BruteForce;
import com.example.javateasers.algorithms.Fibonacci;
import com.example.javateasers.algorithms.TwoPointer;
import com.example.javateasers.api.dto.request.MaximumIndexRequest;
import com.example.javateasers.api.dto.request.TwoPointerRequest;
import com.example.javateasers.api.dto.response.ApiError;
import com.example.javateasers.api.dto.response.FibonacciResponse;
import com.example.javateasers.api.dto.response.MaximumIndexResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/algorithms")
public class AlgorithmController {

    @GetMapping("/fibonacci")
    public FibonacciResponse fibonacci(@RequestParam int n) {
        return new FibonacciResponse(n, Fibonacci.fibonacci(n));
    }

    @PostMapping("/maximum-index")
    public MaximumIndexResponse maximumIndex(@RequestBody MaximumIndexRequest request) {
        int index = BruteForce.maximumIndex(request.numbers());
        return new MaximumIndexResponse(index, request.numbers()[index]);
    }

    @PostMapping ("/palyndrome")
    public boolean isPalyndrome(@RequestBody String str) {
        return com.example.javateasers.algorithms.Palyndrome.isPalyndrome(str);
    }
    
    @PostMapping ("/two-pointer")
    public List<Integer> hasPairWithSum(@RequestBody TwoPointerRequest request) {
        return new TwoPointer().hasPairWithSum(request.getNumbers(), request.getTarget());
    }

    @PostMapping ("/bubble-sort")
    public List<Integer> bubbleSort(@RequestBody int[] arr) {
        return new com.example.javateasers.algorithms.BubbleSort().bubbleSort(arr);
    }   

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleInvalidArgument(IllegalArgumentException exception) {
        return new ApiError(exception.getMessage());
    }

}
