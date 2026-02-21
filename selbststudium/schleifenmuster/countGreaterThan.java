package selbststudium.schleifenmuster;

public class countGreaterThan {
    public static int count(int[] a, int x){
        int counter = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] > x){
                counter++;

            }

        }
        return counter;

    }
    public static void main (String[] args){
        int[] a = {1, 3, 4, 5, 6 , 7, 7};
        int x = 1;
        int result = count(a,x);
        System.out.println(result);
    }
}
