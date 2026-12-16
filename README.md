# URL Shortener

**English** | [Português](README.pt-BR.md)

REST API that generates short URLs and redirects to the original URL.

**Tech stack:** Java 25, Spring Boot, PostgreSQL, Redis and Docker Compose.

## Architecture

![URL shortener system design](docs/system-design.svg)

### Create a short URL (POST)

1. The client sends the original URL.
2. The gateway forwards the request to the application, which validates the URL.
3. The application saves the URL to the database, or reuses the existing record if there is one.
4. The `id` is converted to Base62 and the short URL is returned with `201`.

### Redirect (GET)

1. The client requests `/{code}`.
2. The gateway forwards the request to the application.
3. The application looks up the `code` in Redis. If found, it skips to step 6.
4. If not found, it converts the `code` back to the `id` and queries the database. If the URL does not exist, it returns `404`.
5. It stores the original URL in Redis for 1 hour.
6. It returns `302` with the original URL.

## Data model

`urls` table:

| Column | Description |
|---|---|
| `id` | Primary key, sequential |
| `original_url` | Up to 2048 characters, unique |

The short URL is not stored, because the `code` is derived from the `id`.

## Running locally

Requirements: Java 25 and Docker.

```bash
docker compose up -d
./mvnw spring-boot:run
```

The application runs at `http://localhost:8080`. To try it out:

```bash
curl -X POST http://localhost:8080/v1/urls \
  -H 'Content-Type: application/json' \
  -d '{"originalUrl": "https://www.google.com"}'
```

The API documentation (Swagger UI) is available at `http://localhost:8080/swagger-ui.html`.

There is also a Postman collection in [`postman_collection.json`](postman_collection.json).
