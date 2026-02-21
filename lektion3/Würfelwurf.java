package lektion3;

public class Würfelwurf {
    public static void main(String[] args){
        int x = (int)(Math.random()*6+1);

        if(x == 1) {
            System.out.println("Zahl 1 gewürfelt");
        }
        else if (x == 2) {
            System.out.println("Zahl 2 gewürfelt");
        }
        else if (x == 3) {
            System.out.println("Zahl 3 gewürfelt");
        }
        else if (x == 4) {
            System.out.println("Zahl 4 gewürfelt");

        }
        else if (x == 5) {
            System.out.println("Zahl 5 gewürfetl");
        }
        else if (x == 6){
            System.out.println("Zahl 6 gewürfelt");
        }


    }
}
