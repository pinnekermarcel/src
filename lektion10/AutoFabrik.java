package lektion10;

public class AutoFabrik {
    int produzierteAutos = 0;

    public Auto produziere(String marke, int hubraum, String farbe, int ps, int baujahr){
        produzierteAutos++;
       return new Auto(marke, hubraum, farbe, ps, baujahr);

    }
    public static void main(String[] args){
        AutoFabrik autoFabrik = new AutoFabrik();

        Auto a1 = autoFabrik.produziere("VW", 1400, "blau", 200, 2002 );
        Auto a2 = autoFabrik.produziere("Audi", 2000, "weiss", 300, 2018);

        System.out.println("Es wurden " + autoFabrik.produzierteAutos + " Autos produziert ");
    }
}
