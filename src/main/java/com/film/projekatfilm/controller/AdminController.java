package com.film.projekatfilm.controller;

import com.film.projekatfilm.dto.FilmDTO;
import com.film.projekatfilm.dto.KaznaDTO;
import com.film.projekatfilm.dto.PraviloDTO;
import com.film.projekatfilm.entity.*;
import com.film.projekatfilm.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.*;

@Controller
public class AdminController {

    private final ZanrService zanrService;
    private final FilmService filmService;
    private final PraviloService praviloService;
    private final PrijavapostaService prijavapostaService;
    private final PrijavakomentaraService prijavakomentaraService;
    private final PostService postService;
    private final KomentarService komentarService;
    private final KorisnikService korisnikService;
    private final KaznaService kaznaService;

    public AdminController(ZanrService zanrService, FilmService filmService, PraviloService praviloService, PrijavapostaService prijavapostaService, PrijavakomentaraService prijavakomentaraService, PostService postService, KomentarService komentarService, KorisnikService korisnikService, KaznaService kaznaService) {
        this.zanrService = zanrService;
        this.filmService = filmService;
        this.praviloService = praviloService;
        this.prijavapostaService = prijavapostaService;
        this.prijavakomentaraService = prijavakomentaraService;
        this.postService = postService;
        this.komentarService = komentarService;
        this.korisnikService = korisnikService;
        this.kaznaService = kaznaService;
    }

    @GetMapping("/admin")
    public String adminPage(HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        return "admin";
    }

    @GetMapping("/admin/addFilm")
    public String showAddFilmForm(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        model.addAttribute("filmDTO", new FilmDTO());
        model.addAttribute("zanrovi", zanrService.getAllZanrovi());

        return "addFilm";

    }

    @PostMapping("/admin/addFilm")
    public String addFilm(@Valid @ModelAttribute("filmDTO") FilmDTO filmDTO, BindingResult bindingResult, Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("zanrovi", zanrService.getAllZanrovi());
            return "addFilm";
        }

        Zanr zanr = zanrService.getZanrById(filmDTO.getZanrId());

        Film film = new Film();
        film.setNaziv(filmDTO.getNaziv());
        film.setOpis(filmDTO.getOpis());
        film.setGodina(filmDTO.getGodina());
        film.setTrajanje(filmDTO.getTrajanje());
        film.setZanr(zanr);

        filmService.saveFilm(film);

        return "redirect:/posts";

    }

    @GetMapping("/admin/addPravilo")
    public String showAddRuleForm(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        model.addAttribute("praviloDTO", new PraviloDTO());

        return "addPravilo";

    }

    @PostMapping("/admin/addPravilo")
    public String addPravilo(@Valid @ModelAttribute("praviloDTO") PraviloDTO praviloDTO, BindingResult bindingResult, Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        if (bindingResult.hasErrors()) {
            return "addPravilo";
        }

        if (praviloService.findByNaziv(praviloDTO.getNaziv()) != null) {
            model.addAttribute("error", "Rule with that name already exists");
            return "addPravilo";
        }

        Pravilo pravilo = new Pravilo();
        pravilo.setNaziv(praviloDTO.getNaziv());
        pravilo.setOpis(praviloDTO.getOpis());
        pravilo.aktivanPravilo();
        pravilo.setAdmin(logovanKorisnik);

        praviloService.savePravilo(pravilo);

        return "redirect:/admin";

    }

    @GetMapping("/admin/report")
    public String viewReports(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        List<Prijavaposta> prijavePosta = prijavapostaService.getAllPrijavePost();
        List<Prijavakomentara> prijaveKomentara = prijavakomentaraService.getAllPrijavaKomentara();

        Map<Post, List<Prijavaposta>> grupisanPostReport = new LinkedHashMap<>();
        for (Prijavaposta prijava : prijavePosta) {
            if (!prijava.getStatus().equals("RESOLVED")) {
                grupisanPostReport.computeIfAbsent(prijava.getPost(), post -> new ArrayList<>()).add(prijava);
            }
        }

        Map<Komentar, List<Prijavakomentara>> grupisanCommentReport = new LinkedHashMap<>();
        for (Prijavakomentara prijava : prijaveKomentara) {
            if (!prijava.getStatus().equals("RESOLVED")) {
                grupisanCommentReport.computeIfAbsent(prijava.getKomentar(), comment -> new ArrayList<>()).add(prijava);
            }
        }

        Map<Integer, Boolean> restrictionPost = new HashMap<>();
        for (Post post : grupisanPostReport.keySet()) {
            restrictionPost.put(post.getKorisnik().getId(), kaznaService.aktivnaKazna(post.getKorisnik()));
        }

        Map<Integer, Boolean> restrictionComment = new HashMap<>();
        for (Komentar komentar : grupisanCommentReport.keySet()) {
            restrictionComment.put(komentar.getKorisnik().getId(), kaznaService.aktivnaKazna(komentar.getKorisnik()));
        }

        model.addAttribute("grupisanPostReport", grupisanPostReport);
        model.addAttribute("grupisanCommentReport", grupisanCommentReport);
        model.addAttribute("restrictionPost", restrictionPost);
        model.addAttribute("restrictionComment", restrictionComment);

        return "report";

    }

    @PostMapping("/admin/postReport/{id}")
    public String resolvePostReport(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        Prijavaposta prijava = prijavapostaService.getById(id);

        if (prijava != null) {
            prijava.setStatus("RESOLVED");
            prijavapostaService.savePrijava(prijava);
        }


        return "redirect:/admin/report#post-report-" + prijava.getPost().getId();

    }

    @PostMapping("/admin/deletePost/{id}")
    public String deletePostAdmin(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        Post post = postService.getPostById(id);

        if (post != null) {

            postService.deletePostKorisnik(id);

            prijavapostaService.resolveAllByPost(post);

        }

        return "redirect:/admin/report#post-report-" + post.getId();

    }

    @PostMapping("/admin/commentReport/{id}")
    public String resolveCommentReport(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        Prijavakomentara prijava = prijavakomentaraService.getById(id);

        if (prijava != null) {
            prijava.setStatus("RESOLVED");
            prijavakomentaraService.savePrijava(prijava);
        }

        return "redirect:/admin/report#comment-report-" + prijava.getKomentar().getId();

    }

    @PostMapping("/admin/deleteComment/{id}")
    public String deleteCommentAdmin(@PathVariable Integer id, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        Komentar komentar = komentarService.getKomentarById(id);

        if (komentar != null) {

            komentarService.deleteKomentar(id);

            prijavakomentaraService.resolveAllByKomentar(komentar);

        }

        return "redirect:/admin/report#comment-report-" + komentar.getId();

    }

    @GetMapping("/admin/kazna/{korisnikId}")
    public String kaznaForma(@PathVariable Integer korisnikId, Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        Korisnik korisnik = korisnikService.getKorisnikById(korisnikId);

        if (korisnik == null) {
            return "redirect:/admin/report";
        }

        if (kaznaService.aktivnaKazna(korisnik)) {
            return "redirect:/admin/report";
        }

        KaznaDTO kaznaDTO = new KaznaDTO();
        kaznaDTO.setKorisnikId(korisnikId);

        model.addAttribute("kaznaDTO", kaznaDTO);

        return "addKazna";

    }

    @PostMapping("/admin/kazna")
    public String kaznaKorisnik(@Valid @ModelAttribute("kaznaDTO") KaznaDTO kaznaDTO, BindingResult bindingResult, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null || !logovanKorisnik.getUloga().equals("ADMIN")) {
            return "redirect:/posts";
        }

        if (bindingResult.hasErrors()) {
            return "addKazna";
        }

        Korisnik korisnik = korisnikService.getKorisnikById(kaznaDTO.getKorisnikId());

        if (korisnik == null) {
            return "redirect:/admin/report";
        }

        if (kaznaService.aktivnaKazna(korisnik)) {
            return "redirect:/admin/report";
        }

        Kazna kazna = new Kazna();
        kazna.setTip(kaznaDTO.getTip());
        kazna.setRazlog(kaznaDTO.getRazlog());
        kazna.setDatumPocetka(java.time.Instant.now());

        if (kaznaDTO.isTrajna()) {
            kazna.trajna();
            kazna.setDatumKraja(null);
        } else {
            kazna.nijeTrajna();
            kazna.setDatumKraja(java.time.Instant.now().plusSeconds(7 * 24 * 60 * 60));
        }

        kazna.aktivna();
        kazna.setKorisnik(korisnik);
        kazna.setAdmin(logovanKorisnik);

        kaznaService.saveKazna(kazna);

        return "redirect:/admin/report";

    }

}
