package lektion4;

import java.util.Scanner;

public class primzahlen {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Bitte zu untersuchende Zahl eingeben:");
        int x = sc.nextInt();
        boolean isprime = x >= 2 ? true : false;

        for (int i = 2; i < x; i++) {
            if (x % i == 0) {
                isprime = false;
                break;
            }
        }
        if (isprime = true) {
            System.out.println("Es ist eine Primzahl!");

        }
    }
}