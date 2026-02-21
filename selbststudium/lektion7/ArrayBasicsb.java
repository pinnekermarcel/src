package selbststudium.lektion7;
import java.util.Scanner;
public class ArrayBasicsb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] zahlen = new int[5];//speicher für 5 plätze im Array

        for (int i = 0; i < zahlen.length; i++){//lässt sich 5 zahlen eingeben
            System.out.println("Zahl: " + (i + 1) + " eingeben ");//fragt mit jedem durchlauf nach Zahl
            zahlen[i] = sc.nextInt();
        }
        //sume
        int summe = 0;
        for (int i =0; i < zahlen.length; i++){
            summe = summe + zahlen[i];

        }
        //durchschntt
        double durchschnitt = (double) summe / zahlen.length;

        // Min Max
        int min = zahlen[0];
        int max = zahlen[0];

        for (int i = 0; i < zahlen.length; i++){
            if (zahlen[i] < min ){
                min = zahlen[i];
            }
            if (zahlen[i] > max ){
                max = zahlen[i];
            }
        }

        System.out.println("Summe: " + summe);
        System.out.println("Durchschnitt: " + durchschnitt);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);

        // Neue Zahl suchen und einlesen
        System.out.println("Welche Zahl soll gesucht werden?");
        int x = sc.nextInt();
        boolean gefunden = true;
        int position = -1;
        for(int i = 0; i < zahlen.length; i++){
            if (zahlen[i] == x){
                gefunden = true;
                position = i;
                break;
            }

        }
        if(gefunden){
            System.out.println("Gefunden am Index: " + position);

        }else{
            System.out.println("Zahl wurde nicht gefunden!");
        }
    }
}