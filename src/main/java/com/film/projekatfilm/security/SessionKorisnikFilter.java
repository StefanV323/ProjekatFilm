package com.film.projekatfilm.security;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.repository.KorisnikRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
public class SessionKorisnikFilter extends OncePerRequestFilter {

    private final KorisnikRepository korisnikRepository;

    public SessionKorisnikFilter(KorisnikRepository korisnikRepository) {
        this.korisnikRepository = korisnikRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)
                && request.getSession().getAttribute("logovanKorisnik") == null) {

            String email = authentication.getName();

            Korisnik korisnik = korisnikRepository.findByEmail(email);

            if (korisnik != null) {
                request.getSession().setAttribute("logovanKorisnik", korisnik);
            }

        }

        filterChain.doFilter(request, response);
    }
}
