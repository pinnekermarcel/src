package selbststudium.oop.wdh;

public class Artikel {
    private int nummer;
    private String name;
    private double preis;

    public Artikel(int nummer, String name, double preis){
        this.nummer = nummer;
        this.name = name;
        this.preis = preis;
    }
    public int getNummer(){
        return nummer;
    }
    public String getName(){
        return name;
    }
    public double getPreis(){
        return preis;
    }
    public String toString(){
        return nummer + " - " + name + "(" + preis + "EUR)";
    }
}
