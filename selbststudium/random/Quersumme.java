package selbststudium.random;

import java.util.Scanner;
public class Quersumme {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
                while( x < 1){

                    System.out.println("ERROR!");
                    System.out.println("Neue Zahl: ");

                    x = scanner.nextInt();
                }

                int summe = 0;

                while( x > 0){
                    int ziffer = x % 10;
                    summe = summe + ziffer;
                    x = x / 10;

                }

                System.out.println(summe);




    }
}
