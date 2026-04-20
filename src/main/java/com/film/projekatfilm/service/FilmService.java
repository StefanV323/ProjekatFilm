package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Film;
import com.film.projekatfilm.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<Film> getAllFilms() {
        return filmRepository.findAllByOrderByIdDesc();
    }

    public Film getFilmById(Integer id) {
        return filmRepository.findById(id).orElse(null);
    }

    public void saveFilm(Film film) {
        filmRepository.save(film);
    }

}
