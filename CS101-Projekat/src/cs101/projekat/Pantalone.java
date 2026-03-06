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
public class Pantalone extends Proizvod {

    private TipPantalona tipPantalona;

    public Pantalone() {
    }

    public Pantalone(TipPantalona tipPantalona, String naziv, String sifra, double cena, Velicina velicina) throws SifraNijeValidnaException, CenaNijeValidnaException {
        super(naziv, sifra, cena, velicina);
        this.tipPantalona = tipPantalona;
    }

    public TipPantalona getTipPantalona() {
        return tipPantalona;
    }

    public void setTipPantalona(TipPantalona tipPantalona) {
        this.tipPantalona = tipPantalona;
    }

    @Override
    public String toString() {
        return super.toString()
        + "tip= " + tipPantalona + '}';
    }

}
