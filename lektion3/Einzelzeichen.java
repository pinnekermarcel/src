package lektion3;

import java.util.Scanner;

public class Einzelzeichen {
    public static void main(String[] args) {


        System.out.println("Bitte geben Sie ein einzenes Zeichen ein: ");
        Scanner scanner = new Scanner(System.in);
        char c1 = scanner.nextLine().charAt(0);
        boolean kategorieGefunden = false;

        System.out.println(c1);

        if ((c1 >= '0' && c1 <= '9') || (c1 >= 'a' && c1 <= 'f') || (c1 >= 'A' && c1 <= 'F')) {
            System.out.println("Hexadezimale Ziffer");
            kategorieGefunden = true;
        }
        if ((c1 == '1') || (c1 == '0')){
            System.out.println("Binäre Ziffer");
            kategorieGefunden = true;

        }
        if ((c1 >= '1' && c1 <= '8')) {
            System.out.println("Oktale Ziffer");
            kategorieGefunden= true;
        }
        if ((c1 >= 'A' && c1 <= 'Z')){
            System.out.println("Großbuchstabe");
            kategorieGefunden = true;
        }
        if ( !kategorieGefunden) {
            System.out.println("Unbekannt");
        }

        scanner.close();











    }

}
