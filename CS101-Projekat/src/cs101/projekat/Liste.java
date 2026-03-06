/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cs101.projekat;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Asus
 */
public class Liste {
    static List<Proizvod> listaProizvoda = new ArrayList<>();
     
    public static void dodaj(Proizvod p){
        listaProizvoda.add(p);
        
     
    }

    public static List<Proizvod> getListaProizvoda() {
        return listaProizvoda;
    }

    public static void setListaProizvoda(List<Proizvod> listaProizvoda) {
        Liste.listaProizvoda = listaProizvoda;
    }
    
}
