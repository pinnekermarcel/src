package selbststudium.random;

public class NotenDurchschnitt {
    public static void main (String[] args){

        int [] noten = {7,4,6,9,16,}; // Array erstellt und Werte eingegeben
        double summe = 0, d;

       // System.out.println(noten[4]); // gibt einen Wert aus dem Array aus

        for (int i = 0; i < noten.length; i++){

            System.out.print(noten[i] + " ");
            summe = summe + noten[i];
        }
        d = summe / noten.length;
        System.out.println("Durchschnitt" + d);
    }
}
