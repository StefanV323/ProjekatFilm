package com.film.projekatfilm.controller;

import com.film.projekatfilm.dto.AccountReportDTO;
import com.film.projekatfilm.entity.Kazna;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.service.JasperReportService;
import com.film.projekatfilm.service.KaznaService;
import com.film.projekatfilm.service.KomentarService;
import com.film.projekatfilm.service.PostService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccountController {

    private final PostService postService;
    private final KomentarService komentarService;
    private final KaznaService kaznaService;
    private final JasperReportService jasperReportService;

    public AccountController(PostService postService, KomentarService komentarService, KaznaService kaznaService, JasperReportService jasperReportService) {
        this.postService = postService;
        this.komentarService = komentarService;
        this.kaznaService = kaznaService;
        this.jasperReportService = jasperReportService;
    }

    @GetMapping("/account")
    public String viewAccount(Model model, HttpSession session) {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null) {
            return "redirect:/login";
        }

        long brojPost = postService.countPostByKorisnik(logovanKorisnik);
        long brojKomentara = komentarService.countKomentarByKorisnik(logovanKorisnik);
        Kazna aktivnaKazna = kaznaService.getAktivnaKazna(logovanKorisnik);

        if (aktivnaKazna != null && aktivnaKazna.getDatumKraja() != null) {
            model.addAttribute("datum", kaznaService.formatirajDatum(aktivnaKazna.getDatumKraja()));
        }


        model.addAttribute("korisnik", logovanKorisnik);
        model.addAttribute("brojPost", brojPost);
        model.addAttribute("brojKomentara", brojKomentara);
        model.addAttribute("aktivnaKazna", aktivnaKazna);

        return "account";

    }


    @GetMapping("/account/report")
    public ResponseEntity<byte[]> downloadAccountReport(HttpSession session) throws Exception {

        Korisnik logovanKorisnik = (Korisnik) session.getAttribute("logovanKorisnik");

        if (logovanKorisnik == null) {
            return ResponseEntity.status(302)
                    .header("Location", "/login")
                    .build();
        }

        long brojPost = postService.countPostByKorisnik(logovanKorisnik);
        long brojKomentara = komentarService.countKomentarByKorisnik(logovanKorisnik);
        Kazna aktivnaKazna = kaznaService.getAktivnaKazna(logovanKorisnik);

        AccountReportDTO accountReportDTO = new AccountReportDTO();
        accountReportDTO.setNazivAccount(logovanKorisnik.getNaziv());
        accountReportDTO.setEmailAccount(logovanKorisnik.getEmail());
        accountReportDTO.setUlogaAccount(logovanKorisnik.getUloga());
        accountReportDTO.setPostKorisnika(brojPost);
        accountReportDTO.setKomentariKorisnika(brojKomentara);

        if (aktivnaKazna != null) {
            accountReportDTO.setRestrikcijaTip(aktivnaKazna.getTip());
            accountReportDTO.setRestrikcijaRazlog(aktivnaKazna.getRazlog());

            if (aktivnaKazna.getTrajna() == Kazna.TRAJNA) {
                accountReportDTO.setRestrikcijaTrajanje("Permanent");
            } else {
                accountReportDTO.setRestrikcijaTrajanje(kaznaService.formatirajDatum(aktivnaKazna.getDatumKraja()));
            }
        } else {
            accountReportDTO.setRestrikcijaTip("No restriction");
            accountReportDTO.setRestrikcijaRazlog("");
            accountReportDTO.setRestrikcijaTrajanje("");
        }

        byte[] pdf = jasperReportService.generisiAccountReport(accountReportDTO);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=account_report.pdf")
                .header("Content-Type", "application/pdf")
                .body(pdf);
    }

}
