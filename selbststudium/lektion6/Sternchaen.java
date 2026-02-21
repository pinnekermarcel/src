package selbststudium.lektion6;
import java.util.Scanner;
public class Sternchaen {
    public static void dreieckLinks(int zeilen){
        for (int z = 0; z <= zeilen; z++){

            for (int s = 0; s < z; s++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wie viele Zeilen soll dass Dreieck haben: ");
        int n = scanner.nextInt();

        dreieckLinks(n);


    }
}
