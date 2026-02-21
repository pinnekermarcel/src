package lektion6;

import java.util.Scanner;

public class FakultätSchleife {
    public static long fak(int n ) {
        long ergebnis = 1;

        for (int i = 1; i <= n; i++ ){

            ergebnis = ergebnis * i;

        }
        return ergebnis;

    }
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);

        System.out.println("Bitte Zahl");
        int zahl = sc.nextInt();

        long ergebnis = fak(zahl);
        System.out.println("Fakultät ist " + ergebnis);


    }




}
