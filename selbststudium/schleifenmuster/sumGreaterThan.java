package selbststudium.schleifenmuster;

public class sumGreaterThan {
    public static int sumGreaterThan(int[] a, int x){
        int sum = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] > x){
                sum += a[i];
            }
        }
        return sum;
    }
    public static void main(String[] args){
        int[] a = {1,3, 4,5, 6, 7, 7};
        int x = 4;
        int result = sumGreaterThan(a, x);
        System.out.println(result);
    }
}

