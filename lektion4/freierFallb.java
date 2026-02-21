package lektion4;

import java.util.Scanner;

public class freierFallb {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);//belegt speicher

        System.out.println("Bitte geben Sie eine Falldauer ein");
        double t = scanner.nextDouble();
        double g = 0.5 * 9.80665;
        double Falldauer = g * t * t;
        int i = 1;
        for (i = 1; i <= t; i= i+5) {
            Falldauer = g*i*i;
            Thread.sleep(500);

            System.out.println("Zeit: " + i + "Sekunden: " + "Zürückgelegte Strecke: " + Falldauer);
        }


    }


}


