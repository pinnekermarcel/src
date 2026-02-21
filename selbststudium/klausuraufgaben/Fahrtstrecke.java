package selbststudium.klausuraufgaben;

public class Fahrtstrecke {
    private Zielort start;

    public Fahrtstrecke(){
        start = null;//leere Liste
    }
    public void einfuegen(Zielort z){
        if (start == null){
            start = z;
            return;
        }
        Zielort aktuell = start;
        while(aktuell.getNachfolger() != null){
            aktuell = aktuell.getNachfolger();
        }
        aktuell.setNachfolger(z);
    }
    public Zielort zurueck(){
        return start;
    }
    public int gesamtStrecke(){
        int sum = 0;

        Zielort aktuell = zurueck();
        while(aktuell != null){
            sum += aktuell.getDistanz();
            aktuell = aktuell.getNachfolger();
        }
        return sum;
    }
    public static void main(String[] args){
        Fahrtstrecke f = new  Fahrtstrecke();
        f.einfuegen(new Zielort("Würzburg", 0));
        f.einfuegen(new Zielort("Kitzingen", 20));
        f.einfuegen(new Zielort("Bch", 60));
        System.out.println("Fahrtstrecke: " + f);
        int km = f.gesamtStrecke();
        System.out.println("Gesamtstrecke: " + km + " km");
    }
}
