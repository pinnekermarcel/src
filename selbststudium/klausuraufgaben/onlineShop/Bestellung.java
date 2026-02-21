package selbststudium.klausuraufgaben.onlineShop;

public class Bestellung {
    private int bestellnummer;
    private Artikel[] artikel;
    private int anzahlArtikel;

    public Bestellung(int bestellnummer){
        this.bestellnummer = bestellnummer;
        this.artikel = new Artikel[50];
        this.anzahlArtikel = 0;
    }
    public Artikel[] getArtikel(){
        return artikel;
    }
    public void setArtikel(Artikel[] artikel){
        this.artikel = artikel;
    }
    public boolean einfuegen(Artikel a){
        if(anzahlArtikel >= artikel.length){
            return false;
        }
        artikel[anzahlArtikel] = a;
        anzahlArtikel++;
        return true;
    }
    public boolean loeschen(Artikel a){
        return true;
    }
    public boolean enthaltArtikelname(String artikelname) {
        for (int i = 0; i < anzahlArtikel; i++) {
            if (artikel[i] != null && artikel[i].getName().equals(artikelname)) {
                return true;
            }
        }
        return false;
    }


}
