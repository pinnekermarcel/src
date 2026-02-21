package selbststudium.random;

public class Minsort {
    public static void main (String[] args){

        int[] daten = {38, 17, 5, 2};
        int min = daten[0];
        int max = daten[0];

        for (int i = 1; i < daten.length; i++){
            if (daten[i] < min )
                min = daten[i];
            if (daten[i] > max )
                max = daten[i];




        }
        System.out.println("Minimum " + min);
        System.out.println("Maximum " + max);


    }
}
