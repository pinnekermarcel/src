package lektion5;

import java.util.Scanner;

public class doWhileSchleife {
    public static void main(String[] args){

        int zufallszahl = (int) (Math.random() * 100 + 1);
        Scanner sc = new Scanner(System.in);
        int eingabe;

        do
        {
            eingabe = sc.nextInt();
            if (zufallszahl == eingabe)
                System.out.println("Volltreffer!");
                else if (zufallszahl > eingabe)
                    System.out.println("Die gesuchte Zahl ist größer!");
                else if (zufallszahl < eingabe)
                    System.out.println("Die gesuchte Zahl ist kleiner!");

        }
        while (zufallszahl != eingabe);

    }
}
