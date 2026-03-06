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
public class Proizvod implements DobroDosli{

    private String naziv;
    private String sifra;
    private double cena;
    private Velicina velicina;

    public Proizvod() {
    }

    public Proizvod(String naziv, String sifra, double cena, Velicina velicina) throws SifraNijeValidnaException, CenaNijeValidnaException{
       if(sifra.length() != 7){
           throw new SifraNijeValidnaException(sifra, "Sifra mora imati 7 karaktera!");
       }
       if(cena<0){
           throw new CenaNijeValidnaException(cena, "Cena ne sme biti negativna!");
       }
        this.naziv = naziv;
        this.sifra = sifra;
        this.cena = cena;
        this.velicina = velicina;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) throws SifraNijeValidnaException{
        if(sifra.length() != 7){
           throw new SifraNijeValidnaException(sifra, "Sifra mora imati 7 karaktera!" + sifra);
           
       }
        this.sifra = sifra;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena)throws CenaNijeValidnaException{
        if(cena<0){
           throw new CenaNijeValidnaException(cena, "Cena ne sme biti negativna!");
       }
        this.cena = cena;
    }

    public Velicina getVelicina() {
        return velicina;
    }

    public void setVelicina(Velicina velicina) {
        this.velicina = velicina;
    }

    @Override
    public String toString() {
        return  "{naziv= " + naziv + " " + "sifra= "+ sifra + " " + "velicina= " + velicina + " " + "cena= " + cena + " ";
    }

    @Override
    public void dobroDosli() {
        System.out.println("DOBRO DOSLI U X SHOP!");
        
    }
    
    
}
