package com.example.main.controller;

import com.example.main.dto.MovieDto;
import com.example.main.mapper.Mapper;
import com.example.main.model.Movie;
import com.example.main.service.movie.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("${api.v1.url}/movie")
public class MovieController {


    @Autowired MovieServiceImpl movieService;

    @Autowired Mapper<Movie, MovieDto> mapper;


    @PostMapping("/saveMovie")
    @Transactional
    public ResponseEntity<String> save(@RequestBody MovieDto movieDto) {
        try {
            Movie movie = mapper.mapToEntity(movieDto, Movie.class);
            movieService.save(movie);
            return ResponseEntity.ok("Movie saved successfully");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("/getMovie")
    public ResponseEntity<Movie> getMovie(@RequestParam("movieId") Long id) {
        return movieService.getMovie(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deleteMovie")
    public ResponseEntity<String> deleteMovie(@RequestParam("movieId") Long id) {
        try {
            movieService.deleteMovie(id);
            return ResponseEntity.ok("Movie deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("/getAllMovies")
    public ResponseEntity<List<Movie>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/findMoviesByTitleIsContaining")
    public ResponseEntity<List<Movie>> findMoviesByTitleIsContaining(@RequestParam("movieTitle") String title) {
        return ResponseEntity.ok(movieService.findMoviesByTitleIsContaining(title));
    }
}
