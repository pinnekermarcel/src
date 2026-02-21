package selbststudium.einfacheListen;

public class Zielort {

    private String name;
    private int distanz;
    Zielort next;//muss ncit prv sein

    public Zielort(String name, int distanz){
        this.name = name;
        this.distanz = distanz;
        //this.next = null;//ebenfalls unötig ist autom. null
    }
    public String getName(){
        return this.name;
    }
    public int getDistanz(){
        return this.distanz;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDistanz(int distanz){
        this.distanz = distanz;
    }
   /* public Zielort getNext(){
        return this.next;
    }
    public void setNext(Zielort next){
        this.next = next;
    }*/
    public String toString(){
        return "Ortsname: " + this.name + " Distanz: " + this.distanz + " km";
    }


}
