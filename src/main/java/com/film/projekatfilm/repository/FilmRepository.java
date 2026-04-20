package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Integer> {

    List<Film> findAllByOrderByIdDesc();

}
