package com.film.projekatfilm.dto;

public class AccountReportDTO {

    private String nazivAccount;
    private String emailAccount;
    private String ulogaAccount;
    private long postKorisnika;
    private long komentariKorisnika;
    private String restrikcijaTip;
    private String restrikcijaRazlog;
    private String restrikcijaTrajanje;

    public String getNazivAccount() {
        return nazivAccount;
    }

    public void setNazivAccount(String nazivAccount) {
        this.nazivAccount = nazivAccount;
    }

    public String getEmailAccount() {
        return emailAccount;
    }

    public void setEmailAccount(String emailAccount) {
        this.emailAccount = emailAccount;
    }

    public String getUlogaAccount() {
        return ulogaAccount;
    }

    public void setUlogaAccount(String ulogaAccount) {
        this.ulogaAccount = ulogaAccount;
    }

    public long getPostKorisnika() {
        return postKorisnika;
    }

    public void setPostKorisnika(long postKorisnika) {
        this.postKorisnika = postKorisnika;
    }

    public long getKomentariKorisnika() {
        return komentariKorisnika;
    }

    public void setKomentariKorisnika(long komentariKorisnika) {
        this.komentariKorisnika = komentariKorisnika;
    }

    public String getRestrikcijaTip() {
        return restrikcijaTip;
    }

    public void setRestrikcijaTip(String restrikcijaTip) {
        this.restrikcijaTip = restrikcijaTip;
    }

    public String getRestrikcijaRazlog() {
        return restrikcijaRazlog;
    }

    public void setRestrikcijaRazlog(String restrikcijaRazlog) {
        this.restrikcijaRazlog = restrikcijaRazlog;
    }

    public String getRestrikcijaTrajanje() {
        return restrikcijaTrajanje;
    }

    public void setRestrikcijaTrajanje(String restrikcijaTrajanje) {
        this.restrikcijaTrajanje = restrikcijaTrajanje;
    }
}
