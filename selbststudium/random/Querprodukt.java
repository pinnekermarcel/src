package selbststudium.random;
import java.util.Scanner;
public class Querprodukt {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bitte eine Zahl: ");
        int x = scanner.nextInt();//einlesen

        while(x < 1 || x > 1000000){//testen
            System.out.println("Fehler!");
            System.out.println("Neue Zahl: ");
            x = scanner.nextInt();//neu einlesen

        }
        int produkt = 1;
        while (x > 0){

            int ziffer = x % 10;
            produkt = produkt * ziffer;
            x = x / 10;

        }
        System.out.println(produkt);





    }

}
