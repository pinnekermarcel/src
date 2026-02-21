package selbststudium.arraysd;

public class Ausgabe {

    public static void ausgabe(int[][] feld){
        for(int i = 0; i < feld.length; i++){
            for(int j = 0; j < feld[i].length; j++){
                System.out.print(feld[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        int[][] feld = {
                {3, 1, 4},
                {1, 5, 9},
                {2, 6, 5}
        };
        ausgabe(feld);

    }
}