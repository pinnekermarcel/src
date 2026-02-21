package selbststudium.random;

import java.util.Scanner;
public class Primzahl {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bitte geben Sie eine Zahl ein: ");
        int x = scanner.nextInt();



        for (int k = 2; k <= x ;k++ ) {
            boolean isprime = true;

            for(int i = 2; i < k; i++) {
                if (k % i == 0) {
                    isprime = false;

                    break;
                }
            }
            if (isprime){
                System.out.println(k);

            }



        }











    }
}
