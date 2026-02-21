package selbststudium.math;

public class ArithmetischerMittelwert {
    public static double durchschnitt(int a, int b, int c){
        double ergebnis;
       ergebnis = (a + b + c) / 3.0;
        return ergebnis;
    }
    public static void main(String[] args){
        double e = durchschnitt(4, 6, 7);
        System.out.println(e);
    }
}
