package com.example.movie.controller;

import com.example.movie.dto.Movie;
import com.example.movie.service.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping(value = "/movies", params = {"!page", "!Title", "!Year"})
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/movies")
    public List<Movie> searchMovies(
            @RequestParam(required = false) Integer page,
            @RequestParam(name = "Title", required = false) String title,
            @RequestParam(name = "Year", required = false) Integer year
    ) {
        return movieService.searchMovies(page, title, year);
    }
}
