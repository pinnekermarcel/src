package selbststudium.KlausurUeben;

public class Flasche {
    private String name;
    private String text;
    private int kapazitaet;
    private int fuellstand;

    public Flasche(String name, String text, int kapazitaet){
        if(kapazitaet <= 0){
            throw new RuntimeException("Kapazität muss pos. sein");
        }
        this.name = name;
        this.text = text;
        this.kapazitaet = kapazitaet;
        this.fuellstand = kapazitaet;
    }
    public int reduziereFuellstand(int ml){
        int entnommen = 0;
        if(ml <= this.fuellstand){
            entnommen= ml;
            this.fuellstand -= ml;
        }else{
            entnommen = this.fuellstand;
            this.fuellstand = 0;
        }
        return entnommen;
    }
    public boolean istLeer(){
        if(this.fuellstand > 0){
            return false;
        }

        return true;

    }
    public static void main(String[] args){
        Flasche f1 = new Flasche("PROG1", "süß", 950);
       // System.out.println(f1.reduziereFuellstand(130));
        while(!f1.istLeer()){
            int entnommen = f1.reduziereFuellstand(130);
            System.out.println( entnommen + " ml entnommen");
        }
    }

}
