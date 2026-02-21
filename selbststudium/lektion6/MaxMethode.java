package selbststudium.lektion6;

public class MaxMethode {
    public static int max(int a, int b, int c){
        int m = a;
        if(a < b){
            m = b;
        }
        if(b < c){
            m = c;
        }
        return m;
    }

    public static void main(String[] args){
        int ergebnis = max(4, 8, 9);
        System.out.println("Groesste Zahl: " + ergebnis);
    }
}
