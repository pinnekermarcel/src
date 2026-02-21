package selbststudium.oop;

public class Buch {
    private String titel;
    private int seitenzahl;

    public Buch(String titel, int seitenzahl){
        this.titel = titel;
        this. seitenzahl = seitenzahl;

    }
    public String toString(){
        return "Das Buch heisst " + titel + " und hat " + seitenzahl + " Seiten.";
    }
    public static void main(String[] args){
        Buch a = new Buch("Spognbob", 220);
        System.out.println(a);
    }

}
