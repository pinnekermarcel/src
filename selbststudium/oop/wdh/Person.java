package selbststudium.oop.wdh;

public class Person {
    private String name;
    private int alter;
    private Adresse adresse;

    public Person(String name, int alter, Adresse adresse){
        this.name = name;
        this.alter = alter;
        this.adresse = adresse;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getAlter(){
        return alter;
    }
    public void setAlter(int alter){
        if(alter >= 0){
            this.alter = alter;
        }
    }
    public Adresse getAdresse(){
        return adresse;
    }
    public void setAdresse(Adresse adresse){
        this.adresse = adresse;
    }
    public String toString(){
        return "Name: " + name + " Alter: " + alter + " Adresse: " + adresse;
    }
}
