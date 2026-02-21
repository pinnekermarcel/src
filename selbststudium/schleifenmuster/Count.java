package selbststudium.schleifenmuster;

public class Count {

    public static int CountMultiplesOf3(int [] a){
        int counter = 0;
        for (int i = 0; i < a.length; i++){
            if (a [i] % 3 == 0 ){
                counter++;
            }

        }
        return counter;
    }
    public static void main (String[] args ){
        int[] a = {4, -3, 5, 7, 9, 12 };
        int result = CountMultiplesOf3(a);
        System.out.println("Counter: " + result);
    }
}
