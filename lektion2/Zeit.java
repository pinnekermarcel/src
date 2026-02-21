package lektion2;

public class Zeit {
    public static void main(String[] args) {

        int stunden = 12;
        int minuten = 30;
        int sekunden =0;

        int sekundenSeitMitternacht = stunden * 60 * 60 + minuten * 60 + sekunden;
        int sekundenEinesTages = 24*60*60;
        int verbleibend = sekundenEinesTages - sekundenSeitMitternacht;
        double prozent = (sekundenSeitMitternacht / (sekundenEinesTages)) * 100;

        System.out.println(prozent);

    }
}
