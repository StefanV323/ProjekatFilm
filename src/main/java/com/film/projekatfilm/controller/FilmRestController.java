package com.film.projekatfilm.controller;

import com.film.projekatfilm.entity.Film;
import com.film.projekatfilm.service.FilmService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class FilmRestController {

    private final FilmService filmService;

    public FilmRestController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping("/api/films")
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }

}
