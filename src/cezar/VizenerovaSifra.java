package cezar;

/** Niz Cezarovih sifara: svako slovo kljuca daje drugi pomak. */
public class VizenerovaSifra extends Sifra {
    private String kljuc;

    public VizenerovaSifra(String kljuc) {
        super("Vizenerova sifra");
        setKljuc(kljuc);
    }

    public String getKljuc() {
        return kljuc;
    }

    public void setKljuc(String kljuc) {
        if (kljuc == null || !kljuc.matches("[A-Za-z]+")) {
            throw new IllegalArgumentException("Kljuc sme da sadrzi samo slova A-Z.");
        }
        this.kljuc = kljuc.toUpperCase(java.util.Locale.ROOT);
    }

    @Override
    protected int pomakZa(int redniBrojSlova) {
        return kljuc.charAt(redniBrojSlova % kljuc.length()) - 'A';
    }

    @Override
    public String opis() {
        return getNaziv() + " (kljuc " + kljuc + ")";
    }
}
