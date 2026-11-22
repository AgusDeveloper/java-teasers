package com.example.javateasers.api;

import com.example.javateasers.algorithms.BruteForce;
import com.example.javateasers.algorithms.Fibonacci;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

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

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleInvalidArgument(IllegalArgumentException exception) {
        return new ApiError(exception.getMessage());
    }

    public record FibonacciResponse(int input, long result) {
    }

    public record MaximumIndexRequest(int[] numbers) {
    }

    public record MaximumIndexResponse(int index, int maximum) {
    }

    public record ApiError(String error) {
    }
}
