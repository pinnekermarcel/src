package selbststudium.oop.wdh;

public class Bestellung {
    private int bestellnummer;
    private Artikel[] artikel;
    private int anzahl;

    public Bestellung(int bestellnummer){
        this.bestellnummer = bestellnummer;
        this.artikel = new Artikel[10];
        this.anzahl = 0;
    }
    public boolean fuegeArtikelHinzu(Artikel a){
        if(anzahl >= artikel.length){
            return false;
        }
        if (a == null){
            return false;
        }
        artikel[anzahl] = a;
        anzahl ++;
        return true;
    }
    public double gesamtPreis(){
        double summe = 0;
        for(int i = 0; i < anzahl; i++){
            summe += artikel[i].getPreis();
        }
        return summe;
    }
    public Artikel findeArtikel(int nummer){
        for( int i = 0; i < anzahl; i++){
            if(artikel[i].getNummer() == nummer){
                return artikel[i];
            }
        }
        return null;
    }
    public String toString() {
        String text = "Bestellung " + bestellnummer + ":\n";

        for (int i = 0; i < anzahl; i++) {
            text += "- " + artikel[i].toString() + "\n";
        }

        text += "Gesamt: " + gesamtPreis() + " EUR";
        return text;
    }
    public static void main(String[] args){
        Bestellung b = new Bestellung(1001);
        Artikel a1 = new Artikel(2222, "Kaffee,", 3.99);
        Artikel a2 = new Artikel(2234, "Tee", 1.99);
        Artikel a3 = new Artikel(3345, "Keta", 15.99);
        System.out.println("Hinzufügen a1: "+ b.fuegeArtikelHinzu(a1));
        System.out.println("Hinzufügen a2: "+ b.fuegeArtikelHinzu(a2));
        System.out.println("Hinzufügen a3: "+ b.fuegeArtikelHinzu(a3));
        System.out.println();
        System.out.println(b);
        System.out.println();
        Artikel gefunden = b.findeArtikel(1001);
        System.out.println("Suche 1001: " + gefunden);

        Artikel nichtGefunden= b.findeArtikel(9999);
        System.out.println("Suche 9999: " + nichtGefunden);

    }


}
