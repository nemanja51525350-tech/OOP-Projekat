package cezar;

public class CezarovaSifra extends Sifra {
    private int pomak;

    public CezarovaSifra(int pomak) {
        super("Cezarova sifra");
        setPomak(pomak);
    }

    public int getPomak() {
        return pomak;
    }

    public void setPomak(int pomak) {
        if (pomak < 1 || pomak > 25) {
            throw new IllegalArgumentException("Pomak mora biti od 1 do 25.");
        }
        this.pomak = pomak;
    }

    @Override
    protected int pomakZa(int redniBrojSlova) {
        return pomak;
    }

    @Override
    public String opis() {
        return getNaziv() + " (pomak " + pomak + ")";
    }
}
