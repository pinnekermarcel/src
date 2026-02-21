package selbststudium.oop;

public class Tuer {
    boolean offen;

    public void oeffnen(){
        offen = true;
    }
    public void schliessen(){
        offen = false;
    }
    public String status(){
        if(offen){
            return "offen";
        }else{
            return "zu";
        }
    }
    public static void main(String[] args){
        Tuer a = new Tuer();
        a.schliessen();
        System.out.println(a.status());
    }
}
