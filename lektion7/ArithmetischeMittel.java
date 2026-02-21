package lektion7;

import java.util.Scanner;

public class ArithmetischeMittel {
    public static void main (String[] args)
    {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Anzahl der werte?");
        int n = scanner.nextInt();

        if (n <= 0)//prüfen ob eingabe gültig ist
        {
          System.out.println("Die Anzahl muss größer 0 sein!");
          return;
        }
        //Array erstellen
        double[] messwerte = new double[n];

        for (int i = 0; i < messwerte.length; i++)
        {
            System.out.println((i+1)+ " Wert:");
            messwerte[i] = scanner.nextDouble();
        }
        //Initialisierung der Variablen
        double summe = 0;
        double min = messwerte[0];
        double max = messwerte[0];

        //Schleife zur berechnung
        for(int i = 0; i < messwerte.length; i++)
        {
            double aktuellerWert = messwerte[i];

            summe = summe + aktuellerWert;

            if (aktuellerWert < min)
            {
                min = aktuellerWert;
            }

            if (aktuellerWert > max)
            {
                max = aktuellerWert;
            }
        }
        double mittelWert = summe / n;

        System.out.println("Kleinster Wert: " + min);
        System.out.println("Groesster Wert: " + max);
        System.out.println("Arithmetischer Mittelwert: " + mittelWert);

        //Standartabweichung





    }
}
