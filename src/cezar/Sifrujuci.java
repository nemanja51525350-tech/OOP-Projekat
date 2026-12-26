package cezar;

/** Sve sto moze da sifruje i desifruje tekst. */
public interface Sifrujuci {
    String sifruj(String tekst);

    String desifruj(String tekst);
}
