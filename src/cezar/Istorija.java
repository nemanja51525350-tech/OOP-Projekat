package cezar;

import java.util.ArrayList;
import java.util.List;

public class Istorija {
    private final List<Zapis> zapisi = new ArrayList<>();

    public void dodaj(Zapis zapis) {
        if (zapis == null) {
            throw new IllegalArgumentException("Zapis ne postoji.");
        }
        zapisi.add(zapis);
    }

    public List<Zapis> getZapisi() {
        return List.copyOf(zapisi);
    }

    public void ispisi() {
        if (zapisi.isEmpty()) {
            System.out.println("Istorija je prazna.");
        }
        for (Zapis z : zapisi) {
            System.out.println("- " + z);
        }
    }
}
