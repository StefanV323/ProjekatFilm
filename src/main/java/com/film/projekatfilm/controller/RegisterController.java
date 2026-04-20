package com.film.projekatfilm.controller;

import com.film.projekatfilm.dto.RegisterDTO;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.service.KorisnikService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    private final KorisnikService korisnikService;
    private final PasswordEncoder passwordEncoder;

    public RegisterController(KorisnikService korisnikService, PasswordEncoder passwordEncoder) {
        this.korisnikService = korisnikService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String prikaziRegisterFormu(Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registerDTO") RegisterDTO registerDTO, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            return "register";
        }

        if (!registerDTO.getSifra().equals(registerDTO.getConfirmSifra())) {
            model.addAttribute("error", "Passwords do not match");
            return "register";
        }

        if (korisnikService.findByEmail(registerDTO.getEmail()) != null) {
            model.addAttribute("error", "User with that Email already exists");
            return "register";
        }

        if (korisnikService.findByNaziv(registerDTO.getNaziv()) != null) {
            model.addAttribute("error", "User with that Username already exists");
            return "register";
        }

        Korisnik korisnik = new Korisnik();
        korisnik.setNaziv(registerDTO.getNaziv());
        korisnik.setEmail(registerDTO.getEmail());
        korisnik.setSifra(passwordEncoder.encode(registerDTO.getSifra()));
        korisnik.aktivanKorisnik();
        korisnik.setUloga("USER");
        korisnik.setDatumRegistracije(java.time.Instant.now());

        korisnikService.saveKorisnik(korisnik);

        return "redirect:/login";

    }

}
