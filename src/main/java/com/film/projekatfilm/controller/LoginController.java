package com.film.projekatfilm.controller;

import com.film.projekatfilm.dto.LoginDTO;
import com.film.projekatfilm.service.KorisnikService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    private final KorisnikService korisnikService;

    public LoginController(KorisnikService korisnik) {
        this.korisnikService = korisnik;
    }

    @GetMapping("/login")
    public String prikaziLoginFormu(Model model) {
        model.addAttribute("loginDTO", new LoginDTO());
        return "login";
    }


    @GetMapping("/403")
    public String pristupNeDozvoljen() {
        return "403";
    }

}
