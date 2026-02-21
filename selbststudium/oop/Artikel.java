package selbststudium.oop;

public class Artikel {
   private int artikelnummer;
    private String name;
    private int preis;

    public Artikel(int Artikelnummer, String name, int preis){
        this.artikelnummer = Artikelnummer;
        this.name = name;
        this.preis = preis;
    }
    public int getPreis() {
        return preis;
    }

    public String toString() {
        return artikelnummer + " - " + name + " (" + preis + " Cent)";
    }


}
