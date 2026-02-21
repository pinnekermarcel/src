package selbststudium.schleifenmuster;

public class lastIndexOf {
    public static int lastIndexOf( int[] a, int x){
        for(int i = a.length -1; i >= 0; i-- ){
            if (a[i] == x){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] a = {2, 4, 5, 2};
        int x = 2;
        int result = lastIndexOf(a, x);
        System.out.println("letzte 2 an der Stelle : " + result);
    }
}
