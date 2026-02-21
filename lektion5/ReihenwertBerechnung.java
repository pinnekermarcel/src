package lektion5;

public class ReihenwertBerechnung {
    public static void main(String[] args){

        double summe = 0;
        double summand;
        double k = 1.0;

        do{
            summand = 6.0 * 1.0/Math.pow(k, 2);
            summe = summand;
            k++;
            if (k <= 6)
            System.out.println(summe);

        }
        while( summand >  1E-5);





    }
}
