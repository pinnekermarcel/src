package selbststudium.oop.wdh;

public class Adresse {
    private String strasse;
    private int hausnummer;
    private String plz;
    private String stadt;

    public Adresse(String strasse, int hausnummer, String plz, String stadt ){
        this.strasse = strasse;
        this.hausnummer = hausnummer;
        this.plz = plz;
        this.stadt = stadt;
    }
    public String getStrasse(){
        return strasse;
    }
    public void setStrasse(String strasse){
        this.strasse = strasse;
    }
    public int getHausnummer(){
        return hausnummer;
    }
    public void setHausnummer(int hausnummer){
        this.hausnummer=hausnummer;
    }
    public String getPlz(){
        return plz;
    }
    public void setPlz(String plz){
        this.plz = plz;
    }
    public String getStadt(){
        return stadt;
    }
    public void setStadt(String stadt){
        this.stadt = stadt;
    }
    public String toString(){
        return strasse + " " + hausnummer + ", " + plz + " " + stadt;
    }
}
