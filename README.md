# Java Teasers

A small Java 25 and Spring Boot project for practicing Java teasers and coding challenges.

## Requirements

- JDK 25 (latest LTS)
- Maven 3.6.3 or newer

## Run the application

```bash
mvn spring-boot:run
```

Run this command from the project root and keep the terminal open. Wait for Spring Boot to finish starting before calling an endpoint.

## Call the API endpoints

### Fibonacci

Open this URL in a browser, or call it from a terminal:

```text
http://localhost:8080/api/algorithms/fibonacci?n=10
```

Expected response:

```json
{"input":10,"result":55}
```

The `n` parameter must be between 0 and 92.

### Find the maximum number's index

In a second Bash terminal, send a POST request with a JSON array:

```bash
curl -X POST "http://localhost:8080/api/algorithms/maximum-index" \
  -H "Content-Type: application/json" \
  -d '{"numbers":[2,4,6,3]}'
```

Expected response:

```json
{"index":2,"maximum":6}
```

If the maximum number appears more than once, the first index is returned. Invalid algorithm inputs return HTTP 400 with an error message. Stop the application with `Ctrl+C` in the terminal running it.

### Check for a palindrome

The endpoint path is spelled `palyndrome`:

```bash
curl -X POST "http://localhost:8080/api/algorithms/palyndrome" \
  -H "Content-Type: text/plain" \
  --data "racecar"
```

The response is `true` for `racecar` and `false` for `hello`.

### Find a pair with a target sum

Send a sorted array and the target sum:

```bash
curl -X POST "http://localhost:8080/api/algorithms/two-pointer" \
  -H "Content-Type: application/json" \
  -d '{"numbers":[1,2,3,4,5],"target":9}'
```

Example response:

```json
[4,5]
```

The endpoint returns an empty array (`[]`) when no pair matches.

### Sort numbers with Bubble Sort

Send a JSON array to the `bubble-sort` endpoint:

```bash
curl -X POST "http://localhost:8080/api/algorithms/bubble-sort" \
  -H "Content-Type: application/json" \
  -d '[5,1,4,2]'
```

Example response:

```json
[1,2,4,5]
```

## Run the tests

From the project root, run:

```bash
mvn test
```

## Project structure

```text
src/
├── main/java/com/example/javateasers/
│   ├── JavaTeasersApplication.java
│   ├── api/
│   │   ├── controller/
│   │   │   └── AlgorithmController.java
│   │   └── dto/
│   │       ├── request/
│   │       │   ├── MaximumIndexRequest.java
│   │       │   └── TwoPointerRequest.java
│   │       └── response/
│   │           ├── ApiError.java
│   │           ├── FibonacciResponse.java
│   │           └── MaximumIndexResponse.java
│   └── algorithms/
│       ├── BruteForce.java
│       ├── Fibonacci.java
│   ├── BubbleSort.java
│       ├── Palyndrome.java
│       └── TwoPointer.java
└── test/java/com/example/javateasers/
    ├── api/
    │   └── AlgorithmControllerTest.java
    ├── JavaTeasersApplicationTests.java
    └── algorithms/
        ├── BruteForceTest.java
        └── FibonacciTest.java
```

Add new challenge implementations under `src/main/java/com/example/javateasers/algorithms` and their unit tests under the matching package in `src/test/java`.

## Author

Agutin Portillo
