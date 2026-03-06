/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cs101.projekat;

import java.util.ArrayList;

/**
 *
 * @author Asus
 */
public class Prodavnica {

    private String naziv;
    private String adresa;
    private String radnoVreme;

    public Prodavnica() {
    }

    public Prodavnica(String naziv, String adresa, String radnoVreme) {
        this.naziv = naziv;
        this.adresa = adresa;
        this.radnoVreme = radnoVreme;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getRadnoVreme() {
        return radnoVreme;
    }

    public void setRadnoVreme(String radnoVreme) {
        this.radnoVreme = radnoVreme;
    }

    @Override
    public String toString() {
        return "Prodavnica{" + "naziv=" + naziv + ", adresa=" + adresa + ", radnoVreme=" + radnoVreme + '}';
    }

}
