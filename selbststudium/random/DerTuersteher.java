package selbststudium.random;

import java.util.Scanner;

public class DerTuersteher {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
       /* System.out.println(" Wie alt sind Sie?: ");
        int alter = sc.nextInt();

        if (alter < 18) {
            System.out.println("Du kommst nicht rein!");
        }
        else {
            System.out.println("Willkommen im club! ");
        }*/

        System.out.println("Bitte eine Zahl: ");
        int zahl = sc.nextInt();
         if (zahl >= 10 && zahl <= 100)
        {
            System.out.println("Die Zahl liegt im Wertebereich!");
        }
        else  {
            System.out.println("Die Zahl ist außerhalb!");
        }

    }
}
