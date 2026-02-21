package selbststudium.klausuraufgaben.robot;

public class Roboter {
    private String name;
    private int groesse;
    Roboter next;

    public Roboter(String name, int groesse){
        this.name = name;
        this.groesse = groesse;
    }
    public String getName(){
        return this.name;
    }
    public int getGroesse(){
        return this.groesse;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setGroesse(int groesse){
        this.groesse = groesse;
    }
    public String toString(){
        return "Hallo ich bin " + this.name + ", " + "ich bin " + this.groesse + " Zentimenter gross";
    }
}
