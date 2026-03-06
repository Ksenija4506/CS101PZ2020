/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cs101.projekat;

import com.sun.org.glassfish.external.probe.provider.annotations.Probe;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Asus
 */
public abstract class Korisnik {

    static Scanner sc = new Scanner(System.in);
    static int n;
    static Proizvod p;
    static List<Proizvod> korpa = new ArrayList<>();
    static double racun = 0;

    public static void start() throws FileNotFoundException {

        System.out.println("Da li zelite da pristupite prodavnici kao prodavac ili kao kupac?  1.PRODAVAC  2.KUPAC");
        System.out.println("Vas izbor je: ");
        n = sc.nextInt();
        switch (n) {
            case 1:
                prodavac();
                break;
            case 2:
                kupac();
                break;
            default:
                System.out.println("Niste uneli ispravnu vrednost! Unesite ponovo!");
                start();
        }

    }

    public static void prodavac() throws FileNotFoundException {
        System.out.println("Pristupili ste prodavnici kao prodavac!");
        System.out.println("Da li zelite da izmenite neki proizvod?  1.DA  2.NE");
        System.out.print("Vas izbor je: ");
        n = sc.nextInt();
        switch (n) {
            case 1:
                System.out.println("Vase opcije su:  1.Promenite cenu.  2.Dodajte artikal.  3.Obrisite artikal.");
                System.out.print("Vas izbor je: ");
                n = sc.nextInt();
                switch (n) {
                    case 1:
                        promenaCene();
                        prodavac();
                        break;
                    case 2:
                        Liste.listaProizvoda = dodajArtikal();
                        prodavac();
                        break;
                    case 3:
                        obrisiArtikal();
                        prodavac();
                        break;
                    default:
                        System.out.println("Niste uneli ispravnu vrednost! Unesite ponovo!");
                        start();
                }
        }
    }

    public static void promenaCene() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Lista proizvoda: ");
        System.out.println(Liste.listaProizvoda);
        System.out.println("Unesite sifru artikla kome zelite da promenite cenu: ");
        String s = sc.next();

        if (s.length() != 7) {
            System.out.println("Sifra mora imati 7 karaktera!");
            System.out.println("Nazad na pocetak na promenu cene!");
            promenaCene();
        }

        System.out.println("Unesite novu cenu: ");
        double novaCena = sc.nextDouble();
        for (Proizvod p : Liste.listaProizvoda) {
            if (p.getSifra().equals(s)) {
                try {
                    p.setCena(novaCena);
                    System.out.println(p);
                } catch (CenaNijeValidnaException ex) {
                    ex.getMessage();

                }
            }

        }

        System.out.println("Uspesno ste uneli novu cenu!");
        //try {
        // prodavac();
        //} catch (FileNotFoundException ex) {
        // ex.getMessage();
        // }

    }

    public static List<Proizvod> dodajArtikal() {

        try {
            System.out.println("Koji proizvod zelite do dodate?:  1.Majica  2.Dukserica  3.Haljina  4.Suknja  5.Pantalone");
            n = sc.nextInt();
            switch (n) {
                case 1:
                    Majica m = new Majica();
                    System.out.println("Unesite sifru novog artikla: ");
                    String sifra = sc.next();
                    m.setSifra(sifra);
                    System.out.println("Unesite naziv novog artikla: ");
                    String nazv = sc.next();
                    m.setNaziv(nazv);
                    System.out.println("Unesite velicinu novog artikla: ");
                    String velicina = sc.next();
                    m.setVelicina(Velicina.valueOf(velicina));
                    System.out.println("Unesite cenu novog artikla: ");
                    int cena = sc.nextInt();
                    m.setCena(cena);
                    System.out.println("Unesite tip majice:  bretele, kratkiRukavi, dugiRukavi, bezRukava");
                    String s = sc.next();
                    m.setTipMajice(TipMajice.valueOf(s));
                    System.out.println(m);
                    System.out.println("Uspesno ste uneli novi artikal!");
                    Liste.listaProizvoda.add(m);
                    Fajlovi.write(Liste.listaProizvoda);
                    break;
                case 2:
                    Pantalone p = new Pantalone();
                    System.out.println("Unesite sifru novog artikla: ");
                    sifra = sc.next();
                    p.setSifra(sifra);
                    System.out.println("Unesite naziv novog artikla: ");
                    nazv = sc.next();
                    p.setNaziv(nazv);
                    System.out.println("Unesite velicinu novog artikla: ");
                    velicina = sc.next();
                    p.setVelicina(Velicina.valueOf(velicina));
                    System.out.println("Unesite cenu novog artikla: ");
                    cena = sc.nextInt();
                    p.setCena(cena);
                    System.out.println("Unesite tip pantalona:  farmerke, trenerka, sorc, bermude");
                    s = sc.next();
                    p.setTipPantalona(TipPantalona.valueOf(s));
                    System.out.println(p);
                    System.out.println("Uspesno ste uneli novi artikal!");
                    Liste.listaProizvoda.add(p);
                    Fajlovi.write(Liste.listaProizvoda);
                    break;
                case 3:
                    Dukserica d = new Dukserica();
                    System.out.println("Unesite sifru novog artikla: ");
                    sifra = sc.next();
                    d.setSifra(sifra);
                    System.out.println("Unesite naziv novog artikla: ");
                    nazv = sc.next();
                    d.setNaziv(nazv);
                    System.out.println("Unesite velicinu novog artikla: ");
                    velicina = sc.next();
                    d.setVelicina(Velicina.valueOf(velicina));
                    System.out.println("Unesite cenu novog artikla: ");
                    cena = sc.nextInt();
                    d.setCena(cena);
                    System.out.println("Unesite boju: ");
                    String boja = sc.next();
                    d.setBoja(boja);
                    System.out.println(d);
                    System.out.println("Uspesno ste uneli novi artikal!");
                    Liste.listaProizvoda.add(d);
                    Fajlovi.write(Liste.listaProizvoda);
                    break;
                case 4:
                    Haljina h = new Haljina();
                    System.out.println("Unesite sifru novog artikla: ");
                    sifra = sc.next();
                    h.setSifra(sifra);
                    System.out.println("Unesite naziv novog artikla: ");
                    nazv = sc.next();
                    h.setNaziv(nazv);
                    System.out.println("Unesite velicinu novog artikla: ");
                    velicina = sc.next();
                    h.setVelicina(Velicina.valueOf(velicina));
                    System.out.println("Unesite cenu novog artikla: ");
                    cena = sc.nextInt();
                    h.setCena(cena);
                    System.out.println("Unesite model haljine: svecana, nesvecana");
                    String model = sc.next();
                    h.setModel(Model.valueOf(model));
                    System.out.println("Unesite tip haljine:  kratka, dugacka");
                    String tip = sc.next();
                    h.setTipHaljine(TipHaljine.valueOf(tip));
                    System.out.println(h);
                    System.out.println("Uspesno ste uneli novi artikal!");
                    Liste.listaProizvoda.add(h);
                    Fajlovi.write(Liste.listaProizvoda);
                    break;
                case 5:
                    Suknja suknja = new Suknja();
                    System.out.println("Unesite sifru novog artikla: ");
                    sifra = sc.next();
                    suknja.setSifra(sifra);
                    System.out.println("Unesite naziv novog artikla: ");
                    nazv = sc.next();
                    suknja.setNaziv(nazv);
                    System.out.println("Unesite velicinu novog artikla: ");
                    velicina = sc.next();
                    suknja.setVelicina(Velicina.valueOf(velicina));
                    System.out.println("Unesite cenu novog artikla: ");
                    cena = sc.nextInt();
                    suknja.setCena(cena);
                    System.out.println("Unesite model suknje:  svecana, nesvecana");
                    model = sc.next();
                    suknja.setModel(Model.valueOf(model));
                    System.out.println(suknja);
                    System.out.println("Uspesno ste uneli novi artikal!");
                    Liste.listaProizvoda.add(suknja);
                    Fajlovi.write(Liste.listaProizvoda);
                    break;
            }

        } catch (SifraNijeValidnaException ex) {
            System.out.println("Pogresno uneta sifra! Nazad na pocetak!");
        } catch (CenaNijeValidnaException ex) {
            System.out.println("Pogresno uneta cena! Nazad na pocetak!");
        }

        return Liste.listaProizvoda;

    }

    public static void obrisiArtikal() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Lista artikala: ");
        System.out.println(Liste.listaProizvoda);
        System.out.println("Unesite sifru artikla koji zelite da uklonite: ");
        String s = sc.next();
        if (s.length() != 7) {
            System.out.println("Pogresno ste uneli sifru!");
            System.out.println("Nazad na pocetak !");
            try {
                prodavac();
            } catch (FileNotFoundException ex) {
                ex.getMessage();
            }

        }
        int brojac = 0;
        for (Proizvod p : Liste.listaProizvoda) {
            if (p.getSifra().equals(s)) {

                break;

            }
            brojac++;

        }
        Liste.listaProizvoda.remove(brojac);
        Fajlovi.write(Liste.listaProizvoda);
        System.out.println("Uspesno ste uklonili artikal!");
        System.out.println(Liste.listaProizvoda);
    }

    public static void kupac() {

        System.out.println("1.Prikazite meni sa proizvodima.  2.Izadji iz prodavnice.");
        System.out.print("Vas izbor je: ");
        n = sc.nextInt();
        switch (n) {
            case 1:
                dodajUKorpu();
                break;
            case 2:
                System.out.println("Izasli ste iz prodavnice!");
                System.exit(0);
            default:
                System.out.println("Niste uneli ispravnu vrednost! Unesite ponovo!");
                kupac();
        }
    }

    public static void dodajUKorpu() {
        Scanner sc1 = new Scanner(System.in);

        System.out.println(Liste.listaProizvoda);
        System.out.print("\nUnesite sifru zeljenog proizvoda: ");
        String s = sc.next();
        boolean b = true;

        for (Proizvod p : Liste.listaProizvoda) {
            if (s.equals(p.getSifra())) {
                korpa.add(p);
                racun = racun + p.getCena();
                System.out.println("Uspesno ste dodali " + p.getNaziv() + " u korpu!");
                System.out.println("U vasoj korpi se nalazi:\n " + korpa);

                System.out.println("Da li zelite da nastavite sa kupovinom?  1.DA  2.NE");
                System.out.print("Vas izbor je: ");
                n = sc.nextInt();
                switch (n) {
                    case 1:
                        dodajUKorpu();
                        break;
                    case 2:
                        System.out.println("Uspesno ste zavrsili kupovinu! Vas racun je: " + racun);
                        System.out.println("Gotova kupovina!");
                        System.exit(0);
                        break;
                }
                b = false;
            }

        }
        if (b == true) {
            System.out.println("Pogresan unos! Pokusajte ponovo!");
            dodajUKorpu();

        }

    }
}
