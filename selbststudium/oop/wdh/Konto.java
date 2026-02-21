package selbststudium.oop.wdh;

public class Konto {
    private String inhaber;
    private int kontostand;

    public Konto(String inhaber, int kontostand){
        this.inhaber = inhaber;
        if(kontostand >= 0){
            this.kontostand = kontostand;
        }else{
            this.kontostand = 0;
        }
    }
    public String getInhaber(){
        return inhaber;
    }
    public void setInhaber(String inhaber){
        this.inhaber = inhaber;
    }
    public int getKontostand(){
        return kontostand;
    }
    public void setKontostand(int kontostand){
        if(kontostand >= 0){
            this.kontostand = kontostand;
        }
    }
    public void einzahlen(int betrag){
        if(betrag > 0){
            this.kontostand += betrag;
        }
    }
    public boolean abheben(int betrag){
        if(betrag > 0 && betrag <= kontostand){
            this.kontostand -= betrag;
            return true;
        }
        return false;
    }
    public String toString(){
        return "Inhaber: " + inhaber + ", " + "Kontostand: " + kontostand;
    }
}
