package lektion4;

public class einMalEins {
    public static void main(String[] args) {

        //int a = 1;
        //int i = 1;
        //int Rechnung = a * i;

        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j<= 10; j++) {

                System.out.println( i + " x " + j + " = " + (i*j));
            }
            System.out.println();
        }



    }
}