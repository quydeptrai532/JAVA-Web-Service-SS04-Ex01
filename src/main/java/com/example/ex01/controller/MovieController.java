package com.example.ex01.controller;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList; import java.util.List;



@RestController
@RequestMapping("/api/v1")
public class MovieController {
    @Getter
    @Setter
    static class Movie {

        private String movieId; private String title;

        private String genre; private double rating;

        public Movie(String movieId, String title, String genre, double rating) {

            this.movieId=movieId; this.title=title;

            this.genre=genre; this.rating=rating;

        }

    }

    @GetMapping("/movies")

    public List<Movie> getMovies() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));

        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));

        return movies;

    }

}
