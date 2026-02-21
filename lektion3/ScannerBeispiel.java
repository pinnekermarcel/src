package lektion3;

import java.util.Scanner;

public class ScannerBeispiel {

    public static void main (String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bitte geben Sie eine Zahl ein:");
        int x = scanner.nextInt();
        System .out.print("Bitte geben sie noch eine Zahl ein: ");
        int y = scanner.nextInt();
        System.out.print("Die Summe der beiden Zahlen ist:");
        int result = x+y;
        System.out.println(result);








    }
}

