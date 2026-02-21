package selbststudium.random;
import java.util.Scanner;
public class gesuchteZahl {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int zahl;

        do{
            System.out.println("Bitte geben Sie eine Zahl zwischen 10 und 50 ein");
            zahl = scanner.nextInt();

            if( zahl > 50 || zahl < 10){
                System.out.println("ungültige eingabe!");
            }
        }while(zahl < 10 || zahl > 50);
        System.out.println("gültig!");



    }
}
