package selbststudium.lektion6;

public class MethodeMitRückgabewert {
    public static int betrag(int x){
        if(x <  0){
            return -x;
        }
        return x;

    }
    public static void main(String[] args){
        int b = betrag(5);
        System.out.println(b);
    }

}
