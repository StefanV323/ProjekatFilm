package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Pravilo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PraviloRepository extends JpaRepository<Pravilo, Integer> {

    Pravilo findByNaziv(String naziv);

    List<Pravilo> findByAktivno(Byte aktivno);

}
