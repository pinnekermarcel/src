package selbststudium.klausuraufgaben.dragon;

import java.util.Scanner;

public class main {
    //import java.util.Scanner;
    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);

            Kurs k1 = new Kurs("Karate", 60, 10);
            Kurs k2 = new Kurs("Judo", 90, 12);
            Kurs k3 = new Kurs("Boxen", 30, 8);

            Kurs gewaehlt = null;

            while (gewaehlt == null) {
                System.out.print("Bitte Kursart eingeben (Karate/Judo/WingChun/Boxen/KungFu): ");
                String eingabe = sc.nextLine();

                try {
                    // Hier prüfst du die Eingabe und setzt gewaehlt passend
                    // Wenn keine passt -> throw new RuntimeException(...)
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
            }

            //System.out.println("Kursdauer: " + gewaehlt.getKursdauer() + " Minuten");
           // System.out.println("Maximale Teilnehmerzahl: " + gewaehlt.getMaxTeilnehmer())

    }

}
