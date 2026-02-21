package selbststudium.klausuraufgaben.onlineShop;

public class Kunde {
    private String name;
    private Bestellung[] bestellungen;
    private int anzahlBestellungen;

    public Kunde(String name){
        this.name = name;
        this.bestellungen = new Bestellung[50];
        this.anzahlBestellungen = 0;
    }
    public Bestellung suche(String artikelname){
        for(int i = 0; i < anzahlBestellungen; i++){
            Bestellung b = bestellungen[i];
            if(b != null && b.enthaltArtikelname(artikelname)){
                return b;
            }
        }
        return null;
    }
}
