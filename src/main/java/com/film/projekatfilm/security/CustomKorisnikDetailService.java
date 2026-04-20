package com.film.projekatfilm.security;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.repository.KorisnikRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomKorisnikDetailService implements UserDetailsService {

    private final KorisnikRepository korisnikRepository;

    public CustomKorisnikDetailService(KorisnikRepository korisnikRepository) {
        this.korisnikRepository = korisnikRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Korisnik korisnik = korisnikRepository.findByEmail(email);

        if (korisnik == null) {
            throw new UsernameNotFoundException("User not found: " + email);
        }

        return new User(korisnik.getEmail(), korisnik.getSifra(), korisnik.isAktivan(), true, true, true, List.of(new SimpleGrantedAuthority("ROLE_" + korisnik.getUloga())));

    }

}
