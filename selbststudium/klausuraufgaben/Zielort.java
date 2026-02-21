package selbststudium.klausuraufgaben;

public class Zielort {
    private String name;
    private int distanz;
    private Zielort nachfolger;

    public Zielort(String name, int distanz){
        this.name = name;
        this.distanz = distanz;
        this.nachfolger = null;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getDistanz(){
        return distanz;
    }
    public void setDistanz(int distanz){
        this.distanz = distanz;
    }
    public Zielort getNachfolger(){
        return nachfolger;
    }
    public void setNachfolger(Zielort nachfolger){
        this.nachfolger = nachfolger;
    }
    public String toString(){
        return "Ortsname: " + name +"Distenz: " + distanz + " km";
    }



}
