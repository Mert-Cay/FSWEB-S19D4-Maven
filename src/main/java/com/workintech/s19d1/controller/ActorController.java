package com.workintech.s19d1.controller;

import com.workintech.s19d1.dto.ActorRequest;
import com.workintech.s19d1.dto.ActorResponse;
import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.service.ActorService;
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
@RequestMapping({"/actor", "/actors"})
public class ActorController {

    private final ActorService actorService;

    @GetMapping
    public List<ActorResponse> findAll() {
        List<Actor> allActors = actorService.findAll();
        return Converter.actorResponseConvert(allActors);
    }

    @GetMapping("/{id}")
    public ActorResponse findById(@PathVariable Long id) {
        HollywoodValidation.checkId(id);
        Actor actor = actorService.findById(id);
        return Converter.actorResponseConvert(actor);
    }

    @PostMapping
    public ActorResponse save(@Validated @RequestBody ActorRequest actorRequest) {
        Actor actor = actorRequest.getActor();
        HollywoodValidation.checkActor(actor);
        List<Movie> movies = actorRequest.getMovies();
        if (movies != null) {
            for (Movie movie : movies) {
                HollywoodValidation.checkMovie(movie);
                if (actor.getMovies() == null || !actor.getMovies().contains(movie)) {
                    actor.addMovie(movie);
                }
            }
        }
        Actor savedActor = actorService.save(actor);
        return Converter.actorResponseConvert(savedActor);
    }

    @PutMapping("/{id}")
    public ActorResponse update(@RequestBody Actor actor, @PathVariable Long id) {
        HollywoodValidation.checkId(id);
        HollywoodValidation.checkActor(actor);
        Actor foundActor = actorService.findById(id);
        actor.setMovies(foundActor.getMovies());
        actor.setId(id);
        Actor updatedActor = actorService.save(actor);
        return Converter.actorResponseConvert(updatedActor);
    }

    @DeleteMapping("/{id}")
    public ActorResponse delete(@PathVariable Long id) {
        HollywoodValidation.checkId(id);
        Actor removed = actorService.findById(id);
        actorService.delete(removed);
        return Converter.actorResponseConvert(removed);
    }
}
