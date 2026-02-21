package selbststudium.schleifenmuster;

public class avg {
    public static double average( int[] a){
        int sum = 0;
        for(int i=0; i < a.length; i++){
            sum += a[i];
        }
        return sum / (double) a.length;
    }
    public static void main(String[] args){
        int[] a = {2, 4, 5, 7};
        double avg = average(a);

        System.out.println("Average: " + avg);
    }
}
