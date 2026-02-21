package selbststudium.lektion6;

public class Runden {
    public static int runden(double x){
        /*if(x >= 0){
            int ganz = (int) x;
            double rest = x - ganz;
            if (rest >= 0.5){
                return ganz +1;
            }else{
                return ganz;
            }
        }else{
            return -runden(-x);
        }*/
        return x >= 0 ? (int) (x + 0.5) : (int) (x - 0.5);
    }
    public static double rundenb(double x, int n){
        double faktor = 1.0; //Faktor zum runden auf 1 setzten
        //10^n berechenen ohne Math.pow
        for (int i = 0; i < n; i++){
            faktor = faktor * 10;
        }
        double verschoben = x * faktor;
        int gerundet = runden(verschoben);
        return gerundet / faktor;
    }

    public static void main(String[] args){
        System.out.println(runden(-3.7));
        System.out.println(rundenb(3.8856, 3));
        System.out.println(rundenb(3.8856, 2));

    }
}
