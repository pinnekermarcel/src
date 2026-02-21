package lektion8;

public class Auto {
    private String marke;
    private int hubraumCcm;
    private String farbe;
    private int ps;
    private int baujahr;

    public Auto(String marke, int hubraumCcm, String farbe, int ps, int baujahr){
        this.marke = marke;
        this.hubraumCcm = hubraumCcm;
        this.farbe = farbe;
        this.ps = ps;
        this.baujahr = baujahr;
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
}
