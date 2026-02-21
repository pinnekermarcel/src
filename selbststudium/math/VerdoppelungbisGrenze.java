package selbststudium.math;

public class VerdoppelungbisGrenze {
    public static int verdoppelungBisGrenze(int startwert, int grenze){
        int count = 0;
        while(startwert < grenze){
            startwert *= 2;
            count ++;
        }
        return count;
    }
    public static void main(String[] args ){
        int result = verdoppelungBisGrenze(2, 400);
        System.out.println(result);
    }
}