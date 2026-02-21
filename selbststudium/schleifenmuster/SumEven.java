package selbststudium.schleifenmuster;

public class SumEven {
    public static int sumEven(int n){
        int startwert = 0;
        for(int i = 1; i <= n;i++ ){
            if( i %2 == 0 ){
                startwert += i;
            }
        }
        return startwert;
    }
    public static void main(String[] args){
        int result = sumEven(10);
        System.out.println("Ergebnis: " + result);
    }
}

