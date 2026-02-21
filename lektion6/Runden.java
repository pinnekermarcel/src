package lektion6;

public class Runden {

    public static int runde(double zahl){
       /* double zwischenZahl;
        if (zahl >= 0){
            zwischenZahl = zahl + 0.5;
        }else{
            zwischenZahl = zahl - 0.5;
        }


        int ergebnis = (int) zwischenZahl;
        //return ergebnis; */

        return zahl >= 0 ? (int)(zahl + 0.5):(int)(zahl-0.5);
    }
    public static double rundeAufStellen (double Zahl, int stellen){

        long faktor = 1;
                for (int i=0; i < stellen; i++)
        {
            faktor = faktor * 10;
        }

        double VerschobeneZahl = Zahl * faktor;
        int gerundeteZahl = runde (VerschobeneZahl);
        double ergebnis = (double) gerundeteZahl / faktor;
        return ergebnis;



    }

    public static void main(String[] args)
    {
        double zahl = 3.;
        System.out.println( runde(zahl) );

    }



}
