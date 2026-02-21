package selbststudium.oop;

public class Hund {
    String name;
    int alter;
    String fellfarbe;

    public Hund(String name, int alter, String fellfarbe){
        this.name = name;
        this.alter = alter;
        this.fellfarbe = fellfarbe;
    }
    public void bellen(){
        System.out.println("Wuff! ");
    }
    public String toString(){
        return name + " ist " + alter + " Jahre alt und " + fellfarbe;
    }
    public static void main(String[] args){
        Hund a = new Hund("Bruno", 12, "braun");
        Hund b = new Hund("Matthias", 4, "schwarz");
        System.out.println(a);
        System.out.println(b);
    }
}
