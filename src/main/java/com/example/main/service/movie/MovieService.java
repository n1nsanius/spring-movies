package com.example.main.service.movie;


import com.example.main.model.Movie;

import java.util.List;
import java.util.Optional;

public interface MovieService {

    Movie save(Movie movie);

    Optional<Movie> getMovie(Long id);

    void deleteMovie(Long id);

    List<Movie> getAllMovies();

    List<Movie> findMoviesByTitleIsContaining(String title);
}
