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
public class Haljina extends Proizvod {

    private Model model;
    private TipHaljine tipHaljine;

    public Haljina() {
    }

    public Haljina(Model model, TipHaljine tipHaljine, String naziv, String sifra, double cena, Velicina velicina) throws SifraNijeValidnaException, CenaNijeValidnaException {
        super(naziv, sifra, cena, velicina);
        this.model = model;
        this.tipHaljine = tipHaljine;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public TipHaljine getTipHaljine() {
        return tipHaljine;
    }

    public void setTipHaljine(TipHaljine tipHaljine) {
        this.tipHaljine = tipHaljine;
    }

    @Override
    public String toString() {
        return super.toString()
        + "model= " + model + ", tip= " + tipHaljine + '}';
    }

}
