package com.workintech.s19d1.util;

import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public class HollywoodValidation {

    public static void checkId(Long id) {
        if (id == null || id <= 0) {
            throw new ApiException("Id must be greater than zero: " + id, HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkActor(Actor actor) {
        if (actor == null || actor.getFirstName() == null || actor.getFirstName().isBlank()
                || actor.getLastName() == null || actor.getLastName().isBlank()) {
            throw new ApiException("Actor first name and last name must not be empty", HttpStatus.BAD_REQUEST);
        }
    }

    public static void checkMovie(Movie movie) {
        if (movie == null || movie.getName() == null || movie.getName().isBlank()
                || movie.getDirectorName() == null || movie.getDirectorName().isBlank()) {
            throw new ApiException("Movie name and director name must not be empty", HttpStatus.BAD_REQUEST);
        }
    }
}
