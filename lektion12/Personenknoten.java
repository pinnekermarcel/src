package lektion12;

public class Personenknoten {
    private int alter;
    private String nachname;
    private Personenknoten next;
    private Personenknoten prev;


    public Personenknoten(int alter, String nachname){
        this.alter = alter;
        this.nachname = nachname;
        this.next = null;
        this.prev = null;
    }
    public int getAlter(){
        return this.alter;
    }
    public String getNachname(){
        return this.nachname;
    }
    public Personenknoten getNext(){
        return this.next;
    }
    public Personenknoten getPrev(){
        return this.prev;
    }
    public void setAlter(int alter){
        this.alter = alter;
    }
    public void setNachname(String nachanme){
        this.nachname = nachname;
    }
    public void setNext(Personenknoten next){
        this.next = next;
    }
    public void setPrev(Personenknoten prev){
        this.prev = prev;
    }
}
