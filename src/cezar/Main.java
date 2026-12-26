package cezar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner ulaz = new Scanner(System.in);

    public static void main(String[] args) {
        List<Sifra> sifre = new ArrayList<>();
        sifre.add(new CezarovaSifra(3));
        sifre.add(new Rot13Sifra());
        sifre.add(new VizenerovaSifra("KLJUC"));
        Istorija istorija = new Istorija();

        while (true) {
            System.out.println("\n1) Sifruj  2) Desifruj  3) Dodaj sifru  4) Probij Cezara  5) Istorija  0) Kraj");
            String izbor = procitaj("Izbor: ");
            try {
                switch (izbor) {
                    case "1" -> obradi(sifre, istorija, true);
                    case "2" -> obradi(sifre, istorija, false);
                    case "3" -> dodajSifru(sifre);
                    case "4" -> probij(procitaj("Sifrovan tekst: "));
                    case "5" -> istorija.ispisi();
                    case "0" -> {
                        System.out.println("Dovidjenja!");
                        return;
                    }
                    default -> System.out.println("Nepoznata opcija.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Greska: morate uneti ceo broj.");
            } catch (IllegalArgumentException e) {
                System.out.println("Greska: " + e.getMessage());
            }
        }
    }

    private static String procitaj(String pitanje) {
        System.out.print(pitanje);
        return ulaz.hasNextLine() ? ulaz.nextLine() : "0";
    }

    private static void obradi(List<Sifra> sifre, Istorija istorija, boolean sifrovanje) {
        for (int i = 0; i < sifre.size(); i++) {
            System.out.println((i + 1) + ". " + sifre.get(i).opis()); // polimorfizam
        }
        int broj = Integer.parseInt(procitaj("Broj sifre: ").trim());
        if (broj < 1 || broj > sifre.size()) {
            throw new IllegalArgumentException("Ne postoji sifra sa tim brojem.");
        }
        Sifra sifra = sifre.get(broj - 1);
        Poruka poruka = new Poruka(procitaj("Tekst: "));
        String tekst = sifrovanje ? sifra.sifruj(poruka.getTekst()) : sifra.desifruj(poruka.getTekst());
        System.out.println("Rezultat: " + tekst);
        istorija.dodaj(new Zapis(poruka, new Poruka(tekst), sifra.opis()));
    }

    private static void dodajSifru(List<Sifra> sifre) {
        String vrsta = procitaj("1) Cezarova  2) Vizenerova: ");
        Sifra nova = switch (vrsta) {
            case "1" -> new CezarovaSifra(Integer.parseInt(procitaj("Pomak (1-25): ").strip()));
            case "2" -> new VizenerovaSifra(procitaj("Kljuc: "));
            default -> throw new IllegalArgumentException("Nepoznata vrsta sifre.");
        };
        sifre.add(nova);
        System.out.println("Sifra je dodata.");
    }

    // isprobava svih 25 pomaka
    private static void probij(String tekst) {
        CezarovaSifra sifra = new CezarovaSifra(1);
        for (int p = 1; p <= 25; p++) {
            sifra.setPomak(p);
            System.out.println("Pomak " + p + ": " + sifra.desifruj(tekst));
        }
    }
}
