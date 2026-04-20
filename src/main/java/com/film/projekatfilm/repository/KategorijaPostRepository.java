package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Kategorijaposta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KategorijaPostRepository extends JpaRepository<Kategorijaposta, Integer> {

    List<Kategorijaposta> findAllByOrderByIdDesc();

}
