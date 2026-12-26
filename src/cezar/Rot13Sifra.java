package cezar;

/** Cezarova sifra sa stalnim pomakom 13. */
public class Rot13Sifra extends Sifra {
    public Rot13Sifra() {
        super("ROT13");
    }

    @Override
    protected int pomakZa(int redniBrojSlova) {
        return 13;
    }

    @Override
    public String opis() {
        return getNaziv() + " (stalni pomak 13)";
    }
}
