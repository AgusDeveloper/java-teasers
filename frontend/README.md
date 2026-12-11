# Angular Frontend

This folder contains the Angular frontend for the Java Teasers Spring Boot API. The current screen loads products and displays them in a table.

## Prerequisites

- Node.js and npm
- Docker Compose for PostgreSQL
- JDK 25 and Maven for the Spring Boot API

See the [project README](../README.md) for Java and database setup details.

## Run the application

Start PostgreSQL from the repository root:

```bash
docker compose up -d
```

In a separate terminal, start Spring Boot from the repository root:

```bash
mvn spring-boot:run
```

In another terminal, start Angular with the API proxy enabled:

```bash
cd frontend
npm install
npm start -- --proxy-config proxy.conf.json
```

Open [http://localhost:4200](http://localhost:4200). Keep both the backend and frontend terminals running while using the app.

The development proxy in `proxy.conf.json` forwards `/api` requests to `http://localhost:8080`. This lets the frontend use relative API paths and avoids configuring browser CORS for local development.

## Product API

The backend exposes these product endpoints:

| Method | Path | Purpose | Success response |
| --- | --- | --- | --- |
| `GET` | `/api/products` | List products | `200 OK` with a JSON array |
| `GET` | `/api/products/{id}` | Get a product by ID | `200 OK`; `404 Not Found` if missing |
| `GET` | `/api/products/search?name=Coffee` | Search products by name | `200 OK`; `404 Not Found` if no matches |
| `POST` | `/api/products` | Create a product | `201 Created` |
| `DELETE` | `/api/products/{id}` | Delete a product | `204 No Content`; `404 Not Found` if missing |

Create a product with a JSON body containing its name:

```json
{"name":"Coffee"}
```

The current Angular screen displays the product list. The service also contains create, search, and delete requests; those actions are not yet connected to frontend controls.

## Build and test

Run these commands from `frontend`:

```bash
npm run build
npm test
```

## Troubleshooting

- Ensure Spring Boot is responding at `http://localhost:8080` before loading products.
- Start Angular with `--proxy-config proxy.conf.json`; plain `npm start` does not enable the proxy.
- Check the proxied API with `curl http://localhost:4200/api/products`.
- Stop PostgreSQL from the repository root with `docker compose down`.
