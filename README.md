# OOP-Projekat

Konzolna aplikacija u Javi 21 za sifrovanje i desifrovanje teksta Cezarovom sifrom i srodnim siframa.

## Mogucnosti

- sifrovanje i desifrovanje (Cezarova, ROT13, Vizenerova)
- dodavanje novih Cezarovih i Vizenerovih sifara
- probijanje Cezarove sifre isprobavanjem svih 25 pomaka
- istorija obavljenih operacija (cuva se samo dok program radi)

## Pokretanje

Potrebni su JDK 21 i Eclipse 2023-12 ili noviji.

1. File > Import > General > Existing Projects into Workspace
2. Select archive file, izabrati CezarovaSifra.zip, pa Finish
3. Desni klik na Main.java > Run As > Java Application

## Meni

| Opcija | Radnja |
|---|---|
| 1 | Sifrovanje |
| 2 | Desifrovanje |
| 3 | Dodavanje sifre |
| 4 | Probijanje Cezarove sifre |
| 5 | Istorija |
| 0 | Kraj |

Primer: tekst `Zdravo!` sa pomakom 3 daje `Cgudyr!`.

## Struktura (paket `cezar`)

| Tip | Uloga |
|---|---|
| `Sifrujuci` | interfejs sa metodama `sifruj` i `desifruj` |
| `Sifra` | apstraktni roditelj svih sifara |
| `CezarovaSifra` | pomak od 1 do 25 |
| `Rot13Sifra` | stalni pomak 13 |
| `VizenerovaSifra` | pomak zavisi od slova kljuca |
| `Poruka` | tekst sa proverom ispravnosti |
| `Zapis` | jedna operacija u istoriji |
| `Istorija` | lista zapisa |
| `Main` | meni i pokretanje programa |

## OOP koncepti

- **Enkapsulacija:** privatni atributi, a unete vrednosti se proveravaju pre upisa
- **Nasledjivanje:** tri klase nasledjuju `Sifra`
- **Polimorfizam:** redefinisane metode se pozivaju preko `List<Sifra>`
- **Apstrakcija:** apstraktna klasa `Sifra` i interfejs `Sifrujuci`
- **Kolekcije:** `ArrayList` sifara i zapisa

# Napomena
- projekat koristi java 21

## Ogranicenja

Sifruju se samo slova A-Z i a-z. Ostali znakovi, ukljucujuci slova sa kvacicama, ostaju nepromenjeni. Poruka moze imati najvise 500 znakova.
