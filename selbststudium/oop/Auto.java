package selbststudium.oop;

public class Auto {
    private String marke;
    private int geschwindigkeit;

    public Auto(String marke, int geschwindigkeit ){
        this.marke = marke;
        this.geschwindigkeit = geschwindigkeit;
    }

    public String getMarke(){
        return this.marke;
    }
    public void setMarke(String marke){
        this.marke = marke;
    }
    public int getGeschwindigkeit() {
        return this.geschwindigkeit;
    }
    public void setGeschwindigkeit(int geschwindigkeit){
        if(geschwindigkeit >= 0){
            this.geschwindigkeit = geschwindigkeit;
        }
    }
   /* public String toString(){
        return "Marke: " + this.marke + ", geschwindigkeit: " + this.geschwindigkeit + "kmh";
    }*/
}
