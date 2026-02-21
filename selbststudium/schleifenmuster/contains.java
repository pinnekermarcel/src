package selbststudium.schleifenmuster;

public class contains {
    public static boolean contains (int[] a, int x){
        for(int i = 0; i < a.length; i++){
            if( a[i] == x){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int[] a = {2, 3, 4, 5, 6};
        int x = 4;
        boolean yes = contains(a, x);
        System.out.println(yes);
    }
}
