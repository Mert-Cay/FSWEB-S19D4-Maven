package com.workintech.s19d1.util;

import com.workintech.s19d1.dto.ActorResponse;
import com.workintech.s19d1.dto.MovieResponse;
import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;

import java.util.ArrayList;
import java.util.List;

public class Converter {

    public static List<ActorResponse> actorResponseConvert(List<Actor> actors) {
        List<ActorResponse> responses = new ArrayList<>();
        for (Actor actor : actors) {
            responses.add(actorResponseConvert(actor));
        }
        return responses;
    }

    public static ActorResponse actorResponseConvert(Actor actor) {
        return new ActorResponse(
                actor.getId(),
                actor.getFirstName(),
                actor.getLastName(),
                actor.getBirthDate(),
                actor.getMovies()
        );
    }

    public static List<MovieResponse> movieResponseConvert(List<Movie> movies) {
        List<MovieResponse> responses = new ArrayList<>();
        for (Movie movie : movies) {
            responses.add(movieResponseConvert(movie));
        }
        return responses;
    }

    public static MovieResponse movieResponseConvert(Movie movie) {
        return new MovieResponse(
                movie.getId(),
                movie.getName(),
                movie.getDirectorName(),
                movie.getRating(),
                movie.getReleaseDate(),
                movie.getActors()
        );
    }
}
