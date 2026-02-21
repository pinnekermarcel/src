package selbststudium.Listen;

public class Knoten {
    //1. Daten
    private String name;
    //2. Zeiger zum nächsten KAsten
    private Knoten next;
    //Konstruktor:füllen
    public Knoten(String n){
        this.name = n;
        this.next = null;//Am anfang zeigt er noch nirgendwo hin
    }
    //Getter und setter
    public Knoten getNext(){
        return next;
    }
    public void setNext(Knoten k){
        this.next = k;
    }
    public String getName() {
        return name;
    }

}
