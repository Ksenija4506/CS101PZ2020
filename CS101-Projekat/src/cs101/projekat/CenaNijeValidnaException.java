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
public class CenaNijeValidnaException extends Exception {

    private double cena;

    public CenaNijeValidnaException(double cena, String string) {
        super(string);
        this.cena = cena;
    }

}
