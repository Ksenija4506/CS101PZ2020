/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cs101.projekat;

/**
 *
 * @author Asus
 */
public class Majica extends Proizvod {

    private TipMajice tipMajice;

    public Majica() {
    }

    public Majica(TipMajice tipMajice, String naziv, String sifra, double cena, Velicina velicina) throws SifraNijeValidnaException, CenaNijeValidnaException {
        super(naziv, sifra, cena, velicina);
        this.tipMajice = tipMajice;
    }

    public TipMajice getTipMajice() {
        return tipMajice;
    }

    public void setTipMajice(TipMajice tipMajice) {
        this.tipMajice = tipMajice;
    }

    @Override
    public String toString() {
        return super.toString()
               + "tip= " + tipMajice + '}';
    }

}
