/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cs101.projekat;

import com.sun.media.sound.SoftAbstractResampler;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Asus
 */
public class Projekat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        try {     
            Liste.listaProizvoda = Fajlovi.read();
        } catch (FileNotFoundException ex) {
           ex.getMessage();
           ex.printStackTrace();
        }
     Proizvod p = new Proizvod();
     p.dobroDosli();
    
        Korisnik.start();
    
  
       
        
    
    }
    
}
