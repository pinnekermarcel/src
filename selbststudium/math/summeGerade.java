package selbststudium.math;

public class summeGerade {
    public static int summeGerade(int n){
        int summe = 0;
        if(n < 0){
            return -1;
        }
        for(int i = 0; i <= n ;i++){

            if(i % 2 == 0){
                summe += i;
            }
        }
        return summe;
    }
    public static void main(String[] args){
        int result = summeGerade(20);
        System.out.println(result);
    }
}
