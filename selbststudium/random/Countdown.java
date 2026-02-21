package selbststudium.random;

import java.util.Scanner;

public class Countdown {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("zahl für den start des Countdowns");
        int zahl = scanner.nextInt();

        for (int i = zahl; i >= 0; i-- ){

            System.out.println(i);
        }


    }
}
