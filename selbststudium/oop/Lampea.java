package selbststudium.oop;

public class Lampea {
    private boolean an;

    public void einschalten(){
        an = true;
    }
    public void ausschalten(){
        an = false;
    }
    public String status(){
        if(an){
            return "An";
        }
        return "Aus";
    }
    public String toString(){
        return "Lampe ist:" + status();
    }
    public static void main(String[] args){
        Lampea a = new Lampea();
        a.ausschalten();
        System.out.println(a.status());
        a.einschalten();
        System.out.println(a.status());
    }

}
