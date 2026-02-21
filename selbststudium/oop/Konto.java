package selbststudium.oop;

public class Konto {
    private String inhaber;
    private int kontostand;

    public Konto(String inhaber, int kontostand) {
        this.inhaber = inhaber;
        this.kontostand = kontostand;
    }

    public void einzahlen(int betrag) {
        if (betrag > 0) {
            kontostand = kontostand + betrag;
        }
    }

    public boolean abheben(int betrag) {
        if (betrag <= kontostand) {
            kontostand = kontostand - betrag;
            return true;
        }
        return false;
    }

    public int getKontostand() {
        return kontostand;
    }
    public String getInhaber(){
        return inhaber;
    }

    /*public String toString() {
        return  "der inhaber ist " + inhaber + " und er hat " + kontostand + " auf dem Konto";
    }*/


}
