package selbststudium.klausuraufgaben.sitzplatz;

public class mainS {
    public static void main(String[] args) {

        Sitzplatzreservierung sr = new Sitzplatzreservierung();

        int anzahlReihen = 5;

        char[][] saal = sr.erstelleSaal(anzahlReihen);   // a)
        sr.fuelleSitze(saal);                             // b)

        System.out.println("Saal vor Buchung:");
        sr.ausgeben(saal);                                // d)

        // Beispiel-Buchung (1-basiert, weil du in bucheSitz -1 rechnest)
        sr.bucheSitz(saal, 2, 3);                         // c) Reihe 2, Sitz 3

        System.out.println("\nSaal nach Buchung:");
        sr.ausgeben(saal);                                // d)
    }

}
