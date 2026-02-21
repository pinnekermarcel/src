package lektion2;

public class PqFormel {
    public static void main(String[] args) {

        double p=4;
        double q=2;

        double z1 =  Math.sqrt((p/2)*(p/2)-q);
        double x1 = (-p/2) - z1;
        double x2 = (-p/2) + z1;

        System.out.println("x1: " + x1 + ", x2: " + x2);

    }
}
