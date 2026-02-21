package selbststudium.KlausurUeben;

public class Route {
    private Ort start;
    public Route(){
        start = null;
    }
    public void einfuegen(Ort o){
        if ( start == null){
            start = o;
            return;

        }
        Ort aktuell = start;
        while(aktuell.getNachfolger() != null){
            aktuell = aktuell.getNachfolger();
        }
        aktuell.setNachfolger(o);
    }
    public int gesamtKm(){
        int summe = 0;
        Ort aktuell = start;
        while(aktuell != null){
            summe += aktuell.getEntfernung();
            aktuell = aktuell.getNachfolger();
        }
        return summe;
    }
    public static void main(String[] args){
        Route r = new Route();
        r.einfuegen(new Ort("Wü",0));
        r.einfuegen(new Ort("bch", 40));
        r.einfuegen(new Ort("w", 20));
        System.out.println("route: " + r);
        System.out.println("Gesamt: " + r.gesamtKm() + " km");
    }



}
