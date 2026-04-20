package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Kategorijaposta;
import com.film.projekatfilm.repository.KategorijaPostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KategorijaPostService {

    private final KategorijaPostRepository kategorijaPostRepository;

    public KategorijaPostService(KategorijaPostRepository repository) {
        this.kategorijaPostRepository = repository;
    }

    public List<Kategorijaposta> getAllKategorije() {
        return kategorijaPostRepository.findAllByOrderByIdDesc();
    }

    public Kategorijaposta getKategorijaById(Integer id) {
        return kategorijaPostRepository.findById(id).orElse(null);
    }

}
