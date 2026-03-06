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
public class Dukserica extends Proizvod {

    private String boja;

    public Dukserica() {
    }

    public Dukserica(String boja, String naziv, String sifra, double cena, Velicina velicina) throws SifraNijeValidnaException, CenaNijeValidnaException {
        super(naziv, sifra, cena, velicina);
        this.boja = boja;
    }

    public String getBoja() {
        return boja;
    }

    public void setBoja(String boja) {
        this.boja = boja;
    }

    @Override
    public String toString() {
        return super.toString()
        + "boja= " + boja + '}';
    }

}
