package selbststudium.oop;

public class Getraenk {
    private String name;
   private int volumen;
    private double alkoholgehalt;

    public Getraenk(String name, int volumen, double alkoholgehalt){
        this.name = name;
        this.volumen = volumen;
        this.alkoholgehalt = alkoholgehalt;
    }
    public double berechneAlkoholmenge(){
        double alkoholmenge = volumen * alkoholgehalt * 0.8;
        return alkoholmenge;
    }
    public String toString(){
        double prozent = alkoholgehalt * 100;
        return name + " (" + volumen + "ml " + prozent + "%)";
    }
    public static void main(String[] args){
        Getraenk g = new Getraenk("Bier", 750, 0.05);
        System.out.println(g);
        System.out.println("Alkohol in g: " + g.berechneAlkoholmenge());
    }
}
