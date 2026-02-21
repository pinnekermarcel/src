package selbststudium.oop;

public class ShopTest {
    public static void main(String[] args) {

        // 1) Artikel erstellen
        Artikel a1 = new Artikel(1001, "Schokolade", 129);
        Artikel a2 = new Artikel(1002, "Proteinriegel", 199);
        Artikel a3 = new Artikel(1003, "Wasser", 79);

        // 2) Bestellung erstellen
        Bestellung b = new Bestellung(50001);

        // 3) Artikel hinzufügen
        b.fuegeArtikelHinzu(a1);
        b.fuegeArtikelHinzu(a2);
        b.fuegeArtikelHinzu(a3);

        // 4) Bestellung ausgeben
        System.out.println(b);

        // 5) Optional: Gesamtpreis nochmal extra
        System.out.println("Gesamtpreis (Cent): " + b.gesamtPreis());
    }
}
