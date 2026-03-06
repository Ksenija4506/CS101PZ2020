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
public class Suknja extends Proizvod {

    private Model model;

    public Suknja() {
    }

    public Suknja(Model model, String naziv, String sifra, double cena, Velicina velicina) throws SifraNijeValidnaException, CenaNijeValidnaException {
        super(naziv, sifra, cena, velicina);
        this.model = model;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return super.toString()
        + "model= " + model + '}';
    }

}
