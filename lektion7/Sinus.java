package lektion7;

public class Sinus {
    public static double sin(double x)
    {
     double zaehler = x;
     double nenner = 1.0;
     double summe = x;
     double summand = 1;
     for (int i=3; summand > 1E-15 || summand < -1E-15; i=i + 2)
     {
         zaehler = zaehler * x * x * (-1);
         nenner = nenner * i * (i - 1);

         summand = zaehler / nenner;
         summe = summe + summand;
     }
     return summe;
    }
    public static void main (String[] args )
    {
        sin(1);
        System.out.println(sin(1));

    }
}
