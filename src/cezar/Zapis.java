package cezar;

/** Jedna obavljena operacija. Podaci se posle pravljenja ne menjaju. */
public class Zapis {
    private final Poruka ulaz;
    private final Poruka izlaz;
    private final String opisSifre;

    public Zapis(Poruka ulaz, Poruka izlaz, String opisSifre) {
        if (ulaz == null || izlaz == null || opisSifre == null) {
            throw new IllegalArgumentException("Zapis mora imati sve podatke.");
        }
        // kopije, da izmena originala ne promeni istoriju
        this.ulaz = new Poruka(ulaz.getTekst());
        this.izlaz = new Poruka(izlaz.getTekst());
        this.opisSifre = opisSifre;
    }

    @Override
    public String toString() {
        return opisSifre + ": \"" + ulaz + "\" -> \"" + izlaz + "\"";
    }
}
