package selbststudium.lektion6;

public class Fakultaet {
    public static long ergebnis (long n){
       long ergebnis = 1;

       for (long i = 1; i <=n; i++){
           ergebnis = ergebnis * i;
       }
        return ergebnis;
    }
    public static void main(String[] args){
        System.out.println(ergebnis(3));
    }
}
