package selbststudium.schleifenmuster;

public class indexOfMuster {
    public static int indexOf(int[] a, int x ){
        for(int i = 0; i < a.length; i++){
            if (a[i] == x){
                return i;
            }
        }
        return -1;
    }
    public static void main (String[] args){
        int[] a = {1, 4, 5, 6 ,7, };
        int x = 5;
        int result = indexOf(a, x);
        System.out.println("result: " + result);
    }
}
