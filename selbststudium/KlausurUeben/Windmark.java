package selbststudium.KlausurUeben;

public class Windmark {
    public static double alkoholMasse(double volumenM1, double anteil){

        final double p = 0.8;
        return volumenM1 * anteil * p;
    }
    public static double faktor(char typ){
        double faktor = 0;
        if(typ == 'm'){
            faktor = 0.7;
            return faktor;
        }else if(typ == 'w'){
            faktor = 0.6;
            return faktor;
        }else if(typ == 'j'){
            faktor = 0.5;
            return faktor;
        }
        return -1.0;
    }
    public static double windmark(double A, double gewicht, char typ){
        double r = faktor(typ);
        if (gewicht <= 0){
            return -1.0;
        }
        if(r == -1.0){
            return -1.0;
        }
        return A / (gewicht * r);
    }
    public static void main(String[] args){
        double V = 500;
        double e = 0.05;
        double A = alkoholMasse(V,e);
        System.out.println("Alkoholmasse: " + A + " g.");

        double w = windmark(A, 80.0, 'm');
        if (w == -1.0){
            System.out.println("Fehler bei Eingaben");
            return;
        }
        System.out.println("Promille: " + w);
        if (w > 0.5 ){
            System.out.println("Sie dürfen kein Auto mehr fahren!!");
        }else if(w >0.3){
            System.out.println("Sie sollten kein Auto mehr fahren!!");
        }

    }

}
