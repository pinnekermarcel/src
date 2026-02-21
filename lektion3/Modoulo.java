package lektion3;

import java.util.Scanner;

public class Modoulo {
    public static void main(String[] args){

    Scanner scanner = new Scanner(System.in); //belegt Speicher
    System.out.print("Bitte gebe Sie eine Zahl ein: ");
    int x = scanner.nextInt();

    if (x % 7 == 0) {
        System.out.println("Die Zahl ist durch 7 teilbar");
    }  else {
        System.out.println("Die Zahl ist nicht durch 7 teilbar");
    }

    }





}
