package selbststudium.random;
import java.util.Scanner;
public class Zahlenraten {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int zufallsZahl = (int) (Math.random() * 100 + 1);
        int zahl;

        do {
            System.out.println("Raten Sie: ");
            zahl = scanner.nextInt();

            if (zahl > zufallsZahl) {

                System.out.println("Die gesuchte Zahl ist kleiner");
            } else if (zahl < zufallsZahl) {
                System.out.println("Die gesuchte Zahl ist größer");

            }

        } while (zahl != zufallsZahl);
        System.out.println("Gewonnen!");

    }
}













