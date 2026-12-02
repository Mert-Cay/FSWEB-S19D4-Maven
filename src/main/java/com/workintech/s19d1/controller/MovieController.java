package com.workintech.s19d1.controller;

import com.workintech.s19d1.dto.MovieRequest;
import com.workintech.s19d1.dto.MovieResponse;
import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.service.MovieService;
import com.workintech.s19d1.util.Converter;
import com.workintech.s19d1.util.HollywoodValidation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@AllArgsConstructor
@CrossOrigin("*")
@RestController
@RequestMapping({"/movie", "/movies"})
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public List<MovieResponse> findAll() {
        List<Movie> allMovies = movieService.findAll();
        return Converter.movieResponseConvert(allMovies);
    }

    @GetMapping("/{id}")
    public MovieResponse findById(@PathVariable Long id) {
        HollywoodValidation.checkId(id);
        Movie movie = movieService.findById(id);
        return Converter.movieResponseConvert(movie);
    }

    @PostMapping
    public MovieResponse save(@Validated @RequestBody MovieRequest movieRequest) {
        Movie movie = movieRequest.getMovie();
        HollywoodValidation.checkMovie(movie);
        List<Actor> actors = movieRequest.getActors();
        if (actors != null) {
            for (Actor actor : actors) {
                HollywoodValidation.checkActor(actor);
                if (movie.getActors() == null || !movie.getActors().contains(actor)) {
                    movie.addActor(actor);
                }
                if (actor.getMovies() == null || !actor.getMovies().contains(movie)) {
                    actor.addMovie(movie);
                }
            }
        }
        Movie savedMovie = movieService.save(movie);
        return Converter.movieResponseConvert(savedMovie);
    }

    @PutMapping("/{id}")
    public MovieResponse update(@RequestBody Movie movie, @PathVariable Long id) {
        HollywoodValidation.checkId(id);
        HollywoodValidation.checkMovie(movie);
        Movie foundMovie = movieService.findById(id);
        movie.setActors(foundMovie.getActors());
        movie.setId(id);
        Movie updatedMovie = movieService.save(movie);
        return Converter.movieResponseConvert(updatedMovie);
    }

    @DeleteMapping("/{id}")
    public MovieResponse delete(@PathVariable Long id) {
        HollywoodValidation.checkId(id);
        Movie removed = movieService.findById(id);
        movieService.delete(removed);
        return Converter.movieResponseConvert(removed);
    }
}
