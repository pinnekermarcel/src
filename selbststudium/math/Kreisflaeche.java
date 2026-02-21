package selbststudium.math;

public class Kreisflaeche {
    public static double kreisflaeche(double radius){
        return Math.PI * radius * radius;
    }
    public static void main(String[] args){
        double result = kreisflaeche(7.0);
        System.out.println(result);
    }
}
