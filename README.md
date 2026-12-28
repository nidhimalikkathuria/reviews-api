# Review API

A small Spring Boot REST API for storing scores and feedback on AI-generated responses.

## Built with
Java 17, Spring Boot 4, Spring Data JPA, H2, Maven, JUnit

## Endpoints
| Method | URL | Result |
|---|---|---|
| POST | /api/reviews | Creates a review (201), or 400 if invalid |
| GET | /api/reviews | Lists all reviews |
| GET | /api/reviews/{id} | Returns one review, or 404 if missing |

## Run on Windows
```
.\mvnw.cmd spring-boot:run
```

## Test
```
.\mvnw.cmd test
```