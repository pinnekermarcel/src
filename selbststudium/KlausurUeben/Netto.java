package selbststudium.KlausurUeben;

public class Netto {
    public static double nettoPreis(double bruttoPreis, double mehrwertsteuersatz ){
        return bruttoPreis / (1 + mehrwertsteuersatz);
    }
    public static void main(String[] args){
        System.out.println(nettoPreis(1.07, 0.07));
    }
}
