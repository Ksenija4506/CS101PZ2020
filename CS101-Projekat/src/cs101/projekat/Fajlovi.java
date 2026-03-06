/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cs101.projekat;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Asus
 */
public class Fajlovi {

    public static void write(List<Proizvod> listaProizvoda) {
        try (PrintWriter pw = new PrintWriter("Proizvodi.txt")) {
            for (Proizvod p : listaProizvoda) {
                if (p instanceof Majica) {
                    pw.println("Majica");
                    pw.println(p.getSifra());
                    pw.println(p.getNaziv());
                    pw.println(p.getVelicina());
                    pw.println(p.getCena());
                    pw.println(((Majica) p).getTipMajice());
                }
               else if (p instanceof Dukserica) {
                    pw.println("Dukserica");
                    pw.println(p.getSifra());
                    pw.println(p.getNaziv());
                    pw.println(p.getVelicina());
                    pw.println(p.getCena());
                    pw.println(((Dukserica) p).getBoja());
                }
               else if (p instanceof Haljina) {
                    pw.println("Haljina");
                    pw.println(p.getSifra());
                    pw.println(p.getNaziv());
                    pw.println(p.getVelicina());
                    pw.println(p.getCena());
                    pw.println(((Haljina) p).getModel());
                    pw.println(((Haljina) p).getTipHaljine());
                }
               else if (p instanceof Suknja) {
                    pw.println("Suknja");
                    pw.println(p.getSifra());
                    pw.println(p.getNaziv());
                    pw.println(p.getVelicina());
                    pw.println(p.getCena());
                    pw.println(((Suknja) p).getModel());
                }
               else if (p instanceof Pantalone) {
                    pw.println("Pantalone");
                    pw.println(p.getSifra());
                    pw.println(p.getNaziv());
                    pw.println(p.getVelicina());
                    pw.println(p.getCena());
                    pw.println(((Pantalone) p).getTipPantalona());
                }
              
            }
             pw.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Greska sa fajlom!");
        }

    }

    public static List<Proizvod> read() throws FileNotFoundException {

        Scanner sc = new Scanner(new File("Proizvodi.txt"));
        while (sc.hasNext()) {

            String s = sc.nextLine();
            if (s.equals("Majica")) {

                try {
                    Majica m = new Majica();

                    m.setSifra(sc.nextLine());

                    m.setNaziv(sc.nextLine());

                    m.setVelicina(Velicina.valueOf(sc.next()));

                    m.setCena(sc.nextDouble());
                    sc.nextLine();

                    m.setTipMajice(TipMajice.valueOf(sc.next()));

                    Liste.listaProizvoda.add(m);
                    
                } catch (SifraNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                } catch (CenaNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                }

            } else if (s.equals("Dukserica")) {

                try {
                    Dukserica d = new Dukserica();

                    d.setSifra(sc.nextLine());

                    d.setNaziv(sc.nextLine());

                    d.setVelicina(Velicina.valueOf(sc.next()));

                    d.setCena(sc.nextDouble());
                    sc.nextLine();

                    d.setBoja(sc.nextLine());

                    Liste.listaProizvoda.add(d);
                    

                } catch (SifraNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                } catch (CenaNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                }

            } else if (s.equals("Haljina")) {

                try {
                    Haljina h = new Haljina();

                    h.setSifra(sc.nextLine());

                    h.setNaziv(sc.nextLine());

                    h.setVelicina(Velicina.valueOf(sc.next()));

                    h.setCena(sc.nextDouble());
                    sc.nextLine();

                    h.setModel(Model.valueOf(sc.next()));

                    h.setTipHaljine(TipHaljine.valueOf(sc.next()));

                    Liste.listaProizvoda.add(h);
                    
                } catch (SifraNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                } catch (CenaNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();

                }

            } else if (s.equals("Suknja")) {

                try {
                    Suknja s1 = new Suknja();

                    s1.setSifra(sc.nextLine());

                    s1.setNaziv(sc.nextLine());

                    s1.setVelicina(Velicina.valueOf(sc.next()));

                    s1.setCena(sc.nextDouble());
                    sc.nextLine();

                    s1.setModel(Model.valueOf(sc.next()));

                    Liste.listaProizvoda.add(s1);
                    

                } catch (SifraNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();

                } catch (CenaNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                }

            }
            else if(s.equals("Pantalone")){
            
            try {
                    Pantalone p = new Pantalone();

                    p.setSifra(sc.nextLine());

                    p.setNaziv(sc.nextLine());

                    p.setVelicina(Velicina.valueOf(sc.next()));

                    p.setCena(sc.nextDouble());
                    sc.nextLine();

                    p.setTipPantalona(TipPantalona.valueOf(sc.next()));

                    Liste.listaProizvoda.add(p);
                    

                } catch (SifraNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();

                } catch (CenaNijeValidnaException ex) {
                    ex.getMessage();
                    ex.printStackTrace();
                }
            }
        }
        return Liste.listaProizvoda;

    }
}
