package selbststudium.KlausurUeben;

public class Ort {
    private String name;
    private int entfernung;
    private Ort nachfolger;

    public Ort(String name, int entfernung){
        this.name = name;
        this.entfernung = entfernung;
        this.nachfolger = null;
    }
    public String getName(){
        return name;
    }
    public int getEntfernung(){
        return entfernung;
    }
    public Ort getNachfolger(){
        return nachfolger;
    }
    public void setNachfolger(Ort nachfolger){
        this.nachfolger = nachfolger;
    }


}
