package lektion4;

import java.util.Scanner;


public class Vorbelegund {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Geben Sie eine Zahl ein: ");
        int n = scanner.nextInt();

        int zwischenergebnis = 1;

        for (int i = 2; i <= n; i++)
        {
            zwischenergebnis = zwischenergebnis + i;
            System.out.println(zwischenergebnis);
        }
    }
}
