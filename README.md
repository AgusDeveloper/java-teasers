# Java Teasers

A small Java 25 and Spring Boot project for practicing Java teasers and coding challenges.

## Requirements

- JDK 25 (latest LTS)
- Maven 3.6.3 or newer

## Run the application

Start PostgreSQL in Docker from the project root:

```bash
docker compose up -d
```

The database is `angeles_shop`, available on `localhost:55432`. The Compose file uses
`postgres` / `postgres` credentials for local practice only. The `products` table
is created by the container when its data volume is initialized for the first time.

Run the application:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 25)
export PATH="$JAVA_HOME/bin:$PATH"
mvn spring-boot:run
```

Run this command from the project root and keep the terminal open. Wait for Spring Boot to finish starting before calling an endpoint.

## Call the API endpoints

### Create a product

```bash
curl -X POST "http://localhost:8080/api/products" \
  -H "Content-Type: application/json" \
  -d '{"name":"Coffee"}'
```

The response includes the generated `id` and `createdAt` timestamp.
The app uses Spring Data JPA to read `products` as `Product` entities. Product
creation uses `JdbcTemplate` with PostgreSQL's `INSERT ... RETURNING`; the
`ProductRowMapper` maps the returned row. For SQL assessment practice, continue
writing queries directly in DBeaver.

### Read products

```bash
curl "http://localhost:8080/api/products"
```

You can also connect with `psql` and practice SQL directly:

```bash
docker compose exec postgres psql -U postgres -d angeles_shop
```

For example:

```sql
INSERT INTO products (name) VALUES ('Tea');
SELECT id, created_at, name FROM products ORDER BY id;
UPDATE products SET name = 'Green tea' WHERE name = 'Tea';
DELETE FROM products WHERE name = 'Green tea';
```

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

Stop PostgreSQL when finished with `docker compose down`. Data remains in the
named Docker volume; use `docker compose down -v` only when you want to delete it.

## Run the Angular frontend

The Angular application is in `frontend/` and displays products from the Spring Boot API. Start PostgreSQL and Spring Boot using the steps above, then run these commands from the repository root:

```bash
cd frontend
npm install
npm start -- --proxy-config proxy.conf.json
```

Open [http://localhost:4200](http://localhost:4200). The development proxy forwards `/api` requests to the backend at `http://localhost:8080`. See the [Angular frontend README](frontend/README.md) for additional frontend details.

## Project structure

```text
src/
├── main/java/com/example/javateasers/
│   ├── JavaTeasersApplication.java
│   ├── api/
│   │   ├── controller/
│   │   │   ├── AlgorithmController.java
│   │   │   └── ProductController.java
│   │   └── dto/
│   │       ├── request/
│   │       │   ├── CreateProductRequest.java
│   │       │   ├── MaximumIndexRequest.java
│   │       │   └── TwoPointerRequest.java
│   │       └── response/
│   │           ├── ApiError.java
│   │           ├── FibonacciResponse.java
│   │           ├── MaximumIndexResponse.java
│   │           └── ProductResponse.java
│   ├── algorithms/
│   │   ├── BruteForce.java
│   │   ├── BubbleSort.java
│   │   ├── Fibonacci.java
│   │   ├── Palyndrome.java
│   │   └── TwoPointer.java
│   ├── model/
│   │   └── Product.java
│   ├── repository/
│   │   ├── ProductRepository.java
│   │   ├── ProductJdbcRepository.java
│   │   └── ProductRowMapper.java
│   └── service/
│       ├── ProductService.java
│       └── DefaultProductService.java
└── test/java/com/example/javateasers/
    ├── api/
    │   ├── AlgorithmControllerTest.java
    │   └── ProductControllerTest.java
    ├── service/
    │   └── DefaultProductServiceTest.java
    ├── repository/
    │   ├── ProductJdbcRepositoryTest.java
    │   └── ProductRowMapperTest.java
    ├── JavaTeasersApplicationTests.java
    └── algorithms/
        ├── BruteForceTest.java
        └── FibonacciTest.java
```

Add new challenge implementations under `src/main/java/com/example/javateasers/algorithms` and their unit tests under the matching package in `src/test/java`.

## Author

Agutin Portillo
