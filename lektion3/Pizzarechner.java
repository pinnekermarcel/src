package lektion3;

public class Pizzarechner {
    public static void main(String [] args){

        double durchmesser1 = 30.0;
        double preis1 = 12.0;

        double durchmesser2 = 26.0;
        double preis2 = 10.0;

        double flaeche1 = Math.PI*(durchmesser1/2)*(durchmesser1/2);
        double flaeche2 = Math.PI*(durchmesser2/2)*(durchmesser2/2);

        double verhaeltnis1 = preis1 / flaeche1;
        double verhaeltnis2 = preis2 / flaeche2;

        if (verhaeltnis1 < verhaeltnis2)
            System.out.println("Pizza 1 die bessere Wahl");
        else if (verhaeltnis1 > verhaeltnis2)
            System.out.println("Pizza 2 ist die bessere Wahl");

        else
            System.out.println("beide sind gleich");

    }
}
