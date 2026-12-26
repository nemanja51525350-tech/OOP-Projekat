package cezar;

/** Apstraktni roditelj svih sifara koje pomeraju slova abecede. */
public abstract class Sifra implements Sifrujuci {
    private String naziv;

    public Sifra(String naziv) {
        setNaziv(naziv);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv sifre ne sme biti prazan.");
        }
        this.naziv = naziv.strip();
    }

    /** Pomak za slovo sa datim rednim brojem (broje se samo slova). */
    protected abstract int pomakZa(int redniBrojSlova);

    public abstract String opis();

    @Override
    public String sifruj(String tekst) {
        return obradi(tekst, 1);
    }

    @Override
    public String desifruj(String tekst) {
        return obradi(tekst, -1);
    }

    // smer: 1 za sifrovanje, -1 za desifrovanje
    private String obradi(String tekst, int smer) {
        if (tekst == null) {
            throw new IllegalArgumentException("Tekst ne postoji.");
        }
        StringBuilder rezultat = new StringBuilder();
        int brojSlova = 0;
        for (char c : tekst.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                rezultat.append(pomeri(c, 'A', smer * pomakZa(brojSlova++)));
            } else if (c >= 'a' && c <= 'z') {
                rezultat.append(pomeri(c, 'a', smer * pomakZa(brojSlova++)));
            } else {
                rezultat.append(c); // razmaci, brojevi i ostalo ostaju isti
            }
        }
        return rezultat.toString();
    }

    private char pomeri(char c, char pocetak, int pomak) {
        return (char) (pocetak + (c - pocetak + pomak + 26) % 26);
    }
}
