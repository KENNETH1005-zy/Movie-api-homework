package com.example.movie.service;

import com.example.movie.dto.Movie;
import com.example.movie.dto.MovieResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class MovieService {

    private static final String BASE_URL = "https://jsonmock.hackerrank.com/api/moviesdata/search/";

    private final RestTemplate restTemplate;
    private final ExecutorService executorService = Executors.newFixedThreadPool(8);

    public MovieService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Movie> getAllMovies() {
        return fetchAllPages(null, null);
    }

    public List<Movie> searchMovies(Integer page, String title, Integer year) {
        if (page != null) {
            return fetchPage(page, title, year).getData();
        }

        return fetchAllPages(title, year);
    }

    private List<Movie> fetchAllPages(String title, Integer year) {
        MovieResponse firstPage = fetchPage(1, title, year);
        List<Movie> movies = new ArrayList<>(firstPage.getData());
        int totalPages = firstPage.getTotal_pages();

        List<CompletableFuture<List<Movie>>> futures = new ArrayList<>();
        for (int page = 2; page <= totalPages; page++) {
            int currentPage = page;
            futures.add(CompletableFuture.supplyAsync(
                    () -> fetchPage(currentPage, title, year).getData(),
                    executorService
            ));
        }

        futures.forEach(future -> movies.addAll(future.join()));
        return movies;
    }

    private MovieResponse fetchPage(int page, String title, Integer year) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(BASE_URL)
                .queryParam("page", page);

        if (title != null && !title.isBlank()) {
            builder.queryParam("Title", title);
        }

        if (year != null) {
            builder.queryParam("Year", year);
        }

        MovieResponse response = restTemplate.getForObject(builder.toUriString(), MovieResponse.class);
        return response == null ? new MovieResponse() : response;
    }
}
