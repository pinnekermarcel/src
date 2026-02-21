package selbststudium.oop;

public class Bestellung {
    private int bestellnummer;
    private Artikel[] artikel;
    private int anzahlArtikel = 0;

    public Bestellung(int bestellnummer){
        this.bestellnummer = bestellnummer;
        this.artikel = new Artikel[20];
        this.anzahlArtikel = 0;
    }
    public void fuegeArtikelHinzu(Artikel a){
        if(anzahlArtikel < artikel.length){
            artikel[anzahlArtikel] = a;
            anzahlArtikel++;
        }

    }
    public int gesamtPreis() {
        int summe = 0;
        for (int i = 0; i < artikel.length; i++) {
            summe += artikel[i].getPreis();
        }
        return summe;

    }
    public String toString() {
        String text = "Bestellung Nr: " + bestellnummer + "\n";

        for (int i = 0; i < anzahlArtikel; i++) {
            text += artikel[i] + "\n"; // nutzt Artikel.toString()
        }

        text += "Gesamtpreis: " + gesamtPreis() + " Cent";
        return text;
    }
}
