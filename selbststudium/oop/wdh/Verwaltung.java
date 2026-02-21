package selbststudium.oop.wdh;

public class Verwaltung {

    public static void umzug(Person p, String neueStadt, String neuePlz){
        Adresse a = p.getAdresse();
        a.setStadt(neueStadt);
        a.setPlz(neuePlz);
    }
    public static void main(String[] args){
        Adresse adr = new Adresse("Berlinerstraße", 13, "7380", "Siegen" );
        Person p = new Person( "Herbert", 20, adr);
        System.out.println(p);
        umzug(p, " Bruessel", "3490");
        System.out.println(p);
        Konto a = new Konto("Tommy", 2500);
        System.out.println(a);
        boolean ok = a.abheben(500);
        System.out.println(ok);
        a.abheben(500);
        System.out.println(a);
        a.einzahlen(2000);
        System.out.println(a);


    }
}
