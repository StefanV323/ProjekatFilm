package com.film.projekatfilm.controller;

import com.film.projekatfilm.dto.KomentarDTO;
import com.film.projekatfilm.dto.PostDTO;
import com.film.projekatfilm.entity.*;
import com.film.projekatfilm.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
public class PostController {

    private final PostService postService;
    private final KorisnikService korisnikService;
    private final FilmService filmService;
    private final KategorijaPostService kategorijaPostService;
    private final KomentarService komentarService;
    private final PrijavapostaService prijavapostaService;
    private final PraviloService praviloService;
    private final KaznaService kaznaService;

    public PostController(PostService postService, KorisnikService korisnikService, FilmService filmService, KategorijaPostService kategorijaPostService, KomentarService komentarService, PrijavapostaService prijavapostaService, PraviloService praviloService, KaznaService kaznaService) {
        this.postService = postService;
        this.korisnikService = korisnikService;
        this.filmService = filmService;
        this.kategorijaPostService = kategorijaPostService;
        this.komentarService = komentarService;
        this.prijavapostaService = prijavapostaService;
        this.praviloService = praviloService;
        this.kaznaService = kaznaService;
    }

    private void dodajAtribute(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik != null) {
            model.addAttribute("postBan", kaznaService.postBan(logovanKorisnik) || kaznaService.fullBan(logovanKorisnik));

            model.addAttribute("commentBan", kaznaService.commentBan(logovanKorisnik) || kaznaService.fullBan(logovanKorisnik));
        }

    }

    private void datumFormatiranje(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik != null) {
            Kazna aktivnaKazna = kaznaService.getAktivnaKazna(logovanKorisnik);
            model.addAttribute("aktivnaKazna", aktivnaKazna);

            if (aktivnaKazna != null && aktivnaKazna.getDatumKraja() != null) {
                model.addAttribute("datum", kaznaService.formatirajDatum(aktivnaKazna.getDatumKraja()));
            }
        }

    }

    @GetMapping("/")
    public String home() {
        return "redirect:/posts";
    }


    @GetMapping("/addPost")
    public String addPost(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null) {
            return "redirect:/login";
        }

        if (kaznaService.postBan(logovanKorisnik) || kaznaService.fullBan(logovanKorisnik)) {
            return "redirect:/posts";
        }

        model.addAttribute("postDTO", new PostDTO());
        model.addAttribute("korisnici", korisnikService.getAllKorisnik());
        model.addAttribute("filmovi", filmService.getAllFilms());
        model.addAttribute("kategorije", kategorijaPostService.getAllKategorije());
        return "addPost";
    }

    @PostMapping("/addPost")
    public String savePost(@Valid @ModelAttribute("postDTO") PostDTO postDTO, BindingResult bindingResult, Model model, HttpSession session) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("filmovi", filmService.getAllFilms());
            model.addAttribute("kategorije", kategorijaPostService.getAllKategorije());
            return "addPost";
        }

        Korisnik korisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (korisnik == null) {
            return "redirect:/login";
        }

        if (kaznaService.postBan(korisnik) || kaznaService.fullBan(korisnik)) {
            return "redirect:/posts";
        }

        Film film = filmService.getFilmById(postDTO.getFilmId());
        Kategorijaposta kategorija = kategorijaPostService.getKategorijaById(postDTO.getKategorijaId());

        Post post = new Post();
        post.setNaslov(postDTO.getNaslov());
        post.setSadrzaj(postDTO.getSadrzaj());
        post.setKorisnik(korisnik);
        post.setFilm(film);
        post.setKategorijapost(kategorija);
        post.setDatumKreiranja(java.time.Instant.now());
        post.setBrojPrijava(0);
        post.aktivanPost();

        postService.savePost(post);
        return "redirect:/posts";
    }

    @PostMapping("/deletePost/{id}")
    public String deletePost(@PathVariable Integer id) {
        postService.deletePostKorisnik(id);
        return "redirect:/posts";
    }

    @GetMapping("/post/{id}")
    public String prikaziPost(@PathVariable Integer id, @RequestParam(required = false) String pretraga, Model model, HttpSession session) {

        dodajAtribute(model, session);

        Post post = postService.getPostById(id);

        datumFormatiranje(model, session);

        model.addAttribute("post", post);
        model.addAttribute("komentari", komentarService.getKomentarByPost(post));
        model.addAttribute("komentarDTO", new KomentarDTO());
        model.addAttribute("korisnici", korisnikService.getAllKorisnik());

        return "postDetails";
    }

    @GetMapping("/posts")
    public String prikaziSvePostove(@RequestParam(required = false) String pretraga, Model model, HttpSession session) {

        dodajAtribute(model, session);

        List<Post> posts = postService.getAllPosts();

        datumFormatiranje(model, session);

        Map<Integer, Long> brojKomentara = new HashMap<>();
        for (Post post : posts) {
            brojKomentara.put(post.getId(), komentarService.countKomentarByPost(post));
        }

        model.addAttribute("pravila", praviloService.getAktivnaPravila());
        model.addAttribute("posts", posts);
        model.addAttribute("brojKomentara", brojKomentara);

        return "post";
    }

    @PostMapping("/reportPost/{id}")
    public String reportPost(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        Post post = postService.getPostById(id);

        if (logovanKorisnik == null || post == null) {
            return "redirect:/posts";
        }

        boolean autorPosta = logovanKorisnik.getId().equals(post.getKorisnik().getId());

        if (!autorPosta && !prijavapostaService.prijavio(post, logovanKorisnik)) {

            Prijavaposta prijavaposta = new Prijavaposta();
            prijavaposta.setRazlog("Reported by user");
            prijavaposta.setDatumPrijave(java.time.Instant.now());
            prijavaposta.setStatus("OPEN");
            prijavaposta.setPost(post);
            prijavaposta.setKorisnik(logovanKorisnik);

            prijavapostaService.savePrijava(prijavaposta);

            postService.reportPost(id);

        }

        return "redirect:/posts#post-" + post.getId();

    }

}
