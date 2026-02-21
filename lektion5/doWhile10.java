package lektion5;

import java.util.Scanner;

public class doWhile10 {
    public static void main(String[] args){

        boolean getroffen = false;
        int anzahlVersuche = 0;
        int zufallszahl = (int) (Math.random() * 100 + 1);
        Scanner sc = new Scanner(System.in);
        int eingabe;

        do
        {
            eingabe = sc.nextInt();
            anzahlVersuche++;
            if (zufallszahl == eingabe) {
                getroffen = true;
                System.out.println("Volltreffer!");
            }
            else if (zufallszahl > eingabe)
                System.out.println("Die gesuchte Zahl ist größer!");
            else if (zufallszahl < eingabe)
                System.out.println("Die gesuchte Zahl ist kleiner!");

        }
        while (!getroffen && anzahlVersuche < 10);
        if (getroffen ) System.out.println("Sie haben gewonnen!");
        else System.out.println("Sie haben verloren :( ");

    }
}
