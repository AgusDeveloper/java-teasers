package com.example.javateasers.api.dto.response;

public class FibonacciResponse {

  private final int input;
  private final long result;

  public FibonacciResponse(int input,  long result){
    this.input = input;
    this.result = result;
  }

  public int getInput() {
    return this.input;
  }
  
  public long getResult() {
    return this.result;
  }

}
