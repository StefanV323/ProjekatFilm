package com.film.projekatfilm.controller;

import com.film.projekatfilm.dto.KomentarDTO;
import com.film.projekatfilm.entity.Komentar;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import com.film.projekatfilm.entity.Prijavakomentara;
import com.film.projekatfilm.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class KomentarController {

    private final KomentarService komentarService;
    private final KorisnikService korisnikService;
    private final PostService postService;
    private final PrijavakomentaraService prijavakomentaraService;
    private final KaznaService kaznaService;

    public KomentarController(KomentarService komentarService, KorisnikService korisnikService, PostService postService, PrijavakomentaraService prijavakomentaraService, KaznaService kaznaService) {
        this.komentarService = komentarService;
        this.korisnikService = korisnikService;
        this.postService = postService;
        this.prijavakomentaraService = prijavakomentaraService;
        this.kaznaService = kaznaService;
    }

    @PostMapping("/addComment")
    public String addComment(@Valid @ModelAttribute("komentarDTO") KomentarDTO komentarDTO, BindingResult bindingResult, Model model, HttpSession session) {

        Post post = postService.getPostById(komentarDTO.getPostId());

        if (bindingResult.hasErrors()) {
            model.addAttribute("post", post);
            model.addAttribute("komentari", komentarService.getKomentarByPost(post));
            model.addAttribute("korisnici", korisnikService.getAllKorisnik());
            return "postDetails";
        }

        Korisnik korisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (korisnik == null) {
            return "redirect:/login";
        }

        if (kaznaService.commentBan(korisnik) || kaznaService.fullBan(korisnik)) {
            return "redirect:/post/" + post.getId();
        }

        Komentar komentar = new Komentar();
        komentar.setSadrzaj(komentarDTO.getSadrzaj());
        komentar.setKorisnik(korisnik);
        komentar.setPost(post);
        komentar.setDatumKreiranja(java.time.Instant.now());
        komentar.setBrojPrijava(0);
        komentar.aktivanKomentar();


        komentarService.saveKomentar(komentar);

        return "redirect:/post/" + post.getId();
    }

    @PostMapping("/deleteComment/{id}")
    public String deleteComment(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");
        Komentar komentar = komentarService.getKomentarById(id);

        if (logovanKorisnik == null || komentar == null) {
            return "redirect:/posts";
        }

        boolean autorKomentara = logovanKorisnik.getId().equals(komentar.getKorisnik().getId());
        boolean admin = logovanKorisnik.getUloga().equals("ADMIN");

        if (autorKomentara || admin) {
            komentarService.deleteKomentar(id);
        }

        return "redirect:/post/" + komentar.getPost().getId() + "#comment-" + komentar.getId();

    }

    @PostMapping("/reportComment/{id}")
    public String reportComment(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        Komentar komentar = komentarService.getKomentarById(id);

        if (logovanKorisnik == null || komentar == null) {
            return "redirect:/posts";
        }

        boolean autorKomentara = logovanKorisnik.getId().equals(komentar.getKorisnik().getId());

        if (!autorKomentara && !prijavakomentaraService.prijavio(logovanKorisnik, komentar)) {

            Prijavakomentara prijavakomentara = new Prijavakomentara();
            prijavakomentara.setRazlog("Reported by user");
            prijavakomentara.setDatumPrijave(java.time.Instant.now());
            prijavakomentara.setStatus("OPEN");
            prijavakomentara.setKomentar(komentar);
            prijavakomentara.setKorisnik(logovanKorisnik);

            prijavakomentaraService.savePrijava(prijavakomentara);

            komentarService.reportKomentar(id);

        }

        return "redirect:/post/" + komentar.getPost().getId() + "#comment-" + komentar.getId();

    }

}
