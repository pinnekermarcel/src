package selbststudium.oop;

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
        return name + " ist " + alter + " Jahre alt und Wohnt hier: " + adresse;
    }
    public static void umzug(Person p, String neueStadt, String neuePlz){
        Adresse a = p.getAdresse();
        a.setStadt(neueStadt);
        a.setPlz(neuePlz);

    }
    public static void main(String[] args) {
        Adresse adr = new Adresse("Hauptstr", 1, "97070", "Wuerzburg");
        Person p = new Person("Max", 22, adr);

        System.out.println(p);

        umzug(p, "Nuernberg", "90402");

        System.out.println(p);
    }


}
