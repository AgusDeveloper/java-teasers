# Java Teasers

A small Java 21 and Spring Boot project for practicing Java teasers and coding challenges.

## Requirements

- JDK 21
- Maven 3.6.3 or newer

## Run and test

```bash
mvn spring-boot:run
mvn test
```

## Project structure

```text
src/
├── main/java/com/example/javateasers/
│   ├── JavaTeasersApplication.java
│   └── algorithms/
│       ├── BruteForce.java
│       └── Fibonacci.java
└── test/java/com/example/javateasers/
    ├── JavaTeasersApplicationTests.java
    └── algorithms/
        ├── BruteForceTest.java
        └── FibonacciTest.java
```

Add new challenge implementations under `src/main/java/com/example/javateasers/algorithms` and their unit tests under the matching package in `src/test/java`.
