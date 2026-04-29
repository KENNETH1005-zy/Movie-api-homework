# Movie API Homework

Spring Boot project that calls HackerRank movie data API with `RestTemplate`.

External API:

```text
https://jsonmock.hackerrank.com/api/moviesdata/search/
```

## Run

```bash
mvn spring-boot:run
```

## APIs

Get all movies from all pages. The service fetches page 1 first, reads `total_pages`, then fetches the rest of the pages in parallel with `CompletableFuture`.

```text
GET http://localhost:8080/api/movies
```

Search with query parameters. `page`, `Title`, and `Year` are optional.

```text
GET http://localhost:8080/api/movies?page=1
GET http://localhost:8080/api/movies?Title=spiderman
GET http://localhost:8080/api/movies?Title=spiderman&Year=2014
GET http://localhost:8080/api/movies?page=1&Title=spiderman&Year=2014
```

## Same URL With Different Methods

`MovieController` has two methods for the same `/api/movies` URL:

- `getAllMovies()` handles requests without `page`, `Title`, or `Year`.
- `searchMovies(...)` handles requests with query parameters.
