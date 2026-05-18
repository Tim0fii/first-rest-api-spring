# Movies REST API

Spring Boot REST API for managing movies. Built with Spring Web, Spring Data JPA and H2 in-memory database. Includes Swagger UI for API documentation and testing.

## Tech stack

- Java 21
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA + Hibernate
- H2 Database (in-memory)
- springdoc-openapi 2.8.5 (Swagger UI)
- Maven

## Project structure

```
src/main/java/pl/edu/vistula/firstrestapi
├── FirstRestApiSpringApplication.java
├── movie
│   ├── api
│   │   ├── MovieController.java
│   │   ├── request
│   │   │   ├── MovieRequest.java
│   │   │   └── UpdateMovieRequest.java
│   │   └── response
│   │       └── MovieResponse.java
│   ├── domain
│   │   └── Movie.java
│   ├── repository
│   │   └── MovieRepository.java
│   ├── service
│   │   └── MovieService.java
│   └── support
│       ├── MovieMapper.java
│       ├── MovieExceptionSupplier.java
│       ├── MovieExceptionAdvisor.java
│       └── exception
│           └── MovieNotFoundException.java
└── shared/api/response
    └── ErrorMessageResponse.java
```

## How to run

Requirements: JDK 21, Maven 3.6+.

```bash
mvn clean install
mvn spring-boot:run
```

Or run `FirstRestApiSpringApplication.java` from IntelliJ.

The application starts on `http://localhost:8080`.

## Endpoints

Base URL: `http://localhost:8080/api/v1/movies`

| Method | URL                    | Description     | Success status  |
|--------|------------------------|-----------------|-----------------|
| POST   | `/api/v1/movies`       | Create movie    | 201 Created     |
| GET    | `/api/v1/movies`       | Get all movies  | 200 OK          |
| GET    | `/api/v1/movies/{id}`  | Get movie by id | 200 OK          |
| PUT    | `/api/v1/movies/{id}`  | Update movie    | 200 OK          |
| DELETE | `/api/v1/movies/{id}`  | Delete movie    | 204 No Content  |

When a movie with the given id does not exist, the response is `404 Not Found`:

```json
{ "message": "Movie with id 99 not found" }
```

Swagger UI: `http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Use cases

### 1. Create a movie — POST /api/v1/movies

Request body:

```json
{
  "title": "Inception",
  "director": "Christopher Nolan"
}
```

Response (201 Created):

```json
{
  "id": 1,
  "title": "Inception",
  "director": "Christopher Nolan"
}
```

![Swagger UI](docs/01-swagger.jpg)

### 2. Get all movies — GET /api/v1/movies

Works in a browser too — just open the URL.

Response (200 OK):

```json
[
  { "id": 1, "title": "Inception", "director": "Christopher Nolan" },
  { "id": 2, "title": "The Matrix", "director": "Wachowski Sisters" }
]
```

If there are no movies, the response is an empty array `[]`.

![Create movie POST](docs/02-post-create.jpg)

### 3. Get movie by id — GET /api/v1/movies/{id}

Example: `GET http://localhost:8080/api/v1/movies/1`

Response (200 OK):

```json
{ "id": 1, "title": "Inception", "director": "Christopher Nolan" }
```

If the id does not exist, the response is `404 Not Found` with an error message.

![Get all movies](docs/04-get-all.jpg)
![Get by id](docs/05-get-by-id.jpg)
### 4. Update a movie — PUT /api/v1/movies/{id}

Example: `PUT http://localhost:8080/api/v1/movies/1`

Request body:

```json
{
  "title": "Inception (Director's Cut)",
  "director": "Christopher Nolan"
}
```

Response (200 OK):

```json
{
  "id": 1,
  "title": "Inception (Director's Cut)",
  "director": "Christopher Nolan"
}
```

![Update movie PUT](docs/06-put-update.jpg)

### 5. Delete a movie — DELETE /api/v1/movies/{id}

Example: `DELETE http://localhost:8080/api/v1/movies/1`

Response: `204 No Content` (empty body).

![Delete movie](docs/07-delete.jpg)

## H2 console

The H2 web console is enabled at `http://localhost:8080/console`.

JDBC URL: `jdbc:h2:mem:testdb`
User: `sa`
Password: (empty)

Example query:

```sql
SELECT * FROM MOVIES;
```

![H2 console MOVIES table](docs/08-h2-console.jpg)
