package selbststudium.random;
import java.util.Scanner;
public class Passwort {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String eingabe;
        do {
            System.out.println("Bitte Passowrt: ");
            eingabe = scanner.nextLine();


        }while( !eingabe.equals("Secret123") );
            System.out.println("Zugang gewährt!");






    }
}
