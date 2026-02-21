package selbststudium.oop;

public class Lampe {
    boolean an;

    public void anschalten(){
        an = true;
    }
    public void ausschalten(){
        an = false;

    }
    public String status(){
        if(an){
            return "An";
        } else{
            return "Aus";
        }

    }
    public static void main (String[] args){
        Lampe a = new Lampe();
        Lampe b = new Lampe();
        a.anschalten();
        b.ausschalten();

        System.out.println(a.status());
        System.out.println(b.status());
    }

}
