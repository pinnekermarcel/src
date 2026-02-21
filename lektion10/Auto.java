package lektion10;

public class Auto {
    private String marke;
    private int hubraumCcm;
    private String farbe;
    private int ps;
    private int baujahr;

    static int produzierteAutos = 0;

    public Auto(String marke, int hubraumCcm, String farbe, int ps, int baujahr){
        this.marke = marke;
        this.hubraumCcm = hubraumCcm;
        this.farbe = farbe;
        this.ps = ps;
        this.baujahr = baujahr;
        produzierteAutos++;
    }
    public String getMarke(){
        return marke;
    }
    public int gethubraumCcm(){
        return hubraumCcm;
    }
    public String getfarbe(){
        return farbe;
    }
    public int getps(){
        return ps;
    }
    public int getbaujahr(){
        return baujahr;
    }
    public String toString() {
        return "Auto{" +
                "Marke='" + marke + '\'' +
                ", Hubraum=" + hubraumCcm + " ccm" +
                ", Farbe='" + farbe + '\'' +
                ", PS=" + ps +
                ", Baujahr=" + baujahr +
                '}';
    }
    public static void main(String[] args){
        Auto a1 = new Auto("VW", 1400, "blau", 200, 2002 );
        Auto a2 = new Auto("Audi", 2000, "weiss", 300, 2018);
    }
}
