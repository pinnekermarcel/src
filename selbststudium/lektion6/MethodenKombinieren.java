package selbststudium.lektion6;
import java.util.Scanner;
public class MethodenKombinieren {

    public static int einlesenZahl(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Zahl eingeben: ");
        return sc.nextInt();

    }
    public static boolean istGerade(int x){
        return x % 2 == 0;
    }
    public static void ausgeben(boolean wert){
        System.out.println("Ergebnis: "+ wert);
    }
    public static void main (String[] args){
        int z = einlesenZahl();
        boolean ergebnis = istGerade(z);
        ausgeben(ergebnis);
    }
}
