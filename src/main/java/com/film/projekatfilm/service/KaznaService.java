package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Kazna;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.repository.KaznaRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class KaznaService {

    private final KaznaRepository kaznaRepository;

    public KaznaService(KaznaRepository kaznaRepository) {
        this.kaznaRepository = kaznaRepository;
    }

    public void saveKazna(Kazna kazna) {
        kaznaRepository.save(kazna);
    }

    public boolean aktivnaKazna(Korisnik korisnik) {

        List<Kazna> kazne = kaznaRepository.findByKorisnikAndAktivna(korisnik, Kazna.AKTIVAN);


        return datum(kazne);
    }

    public List<Kazna> getAktivneKazne(Korisnik korisnik) {
        return kaznaRepository.findByKorisnikAndAktivna(korisnik, Kazna.AKTIVAN);
    }

    public boolean postBan(Korisnik korisnik) {

        List<Kazna> kazne = kaznaRepository.findByKorisnikAndTipAndAktivna(korisnik, "POST_BAN", Kazna.AKTIVAN);

        return datum(kazne);
    }

    public boolean commentBan(Korisnik korisnik) {

        List<Kazna> kazne = kaznaRepository.findByKorisnikAndTipAndAktivna(korisnik, "COMMENT_BAN", Kazna.AKTIVAN);

        return datum(kazne);
    }

    public boolean fullBan(Korisnik korisnik) {

        List<Kazna> kazne = kaznaRepository.findByKorisnikAndTipAndAktivna(korisnik, "FULL_BAN", Kazna.AKTIVAN);

        return datum(kazne);
    }

    public Kazna getAktivnaKazna(Korisnik korisnik) {

        List<Kazna> kazne = kaznaRepository.findByKorisnikAndAktivna(korisnik, Kazna.AKTIVAN);

        Instant sada = Instant.now();

        for (Kazna kazna : kazne) {
            if (kazna.getTrajna() == Kazna.TRAJNA) {
                return kazna;
            }

            if (kazna.getDatumKraja() != null && kazna.getDatumKraja().isAfter(sada)) {
                return kazna;
            }
        }

        return null;

    }

    public String formatirajDatum(Instant datum) {
        if (datum == null) {
            return "";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss").withZone(ZoneId.systemDefault());

        return formatter.format(datum);

    }

    private boolean datum(List<Kazna> kazne) {

        Instant sada = Instant.now();

        for (Kazna kazna : kazne) {
            if (kazna.getTrajna() == Kazna.TRAJNA) {
                return true;
            }

            if (kazna.getDatumKraja() != null && kazna.getDatumKraja().isAfter(sada)) {
                return true;
            }
        }

        return false;
    }

}
