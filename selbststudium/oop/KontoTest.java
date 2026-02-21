package selbststudium.oop;

public class KontoTest {

    public static void main(String[] args) {
        Konto a = new Konto("Peter", 2500);
        System.out.println("der inhaber ist " + a.getInhaber() + " und er hat " + a.getKontostand() + " auf dem Konto");
        // System.out.print(a);
    }



}
