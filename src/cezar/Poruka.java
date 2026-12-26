package cezar;

public class Poruka {
    private String tekst;

    public Poruka(String tekst) {
        setTekst(tekst);
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        if (tekst == null || tekst.isBlank()) {
            throw new IllegalArgumentException("Poruka ne sme biti prazna.");
        }
        if (tekst.length() > 500) {
            throw new IllegalArgumentException("Poruka moze imati najvise 500 znakova.");
        }
        this.tekst = tekst;
    }

    @Override
    public String toString() {
        return tekst;
    }
}
