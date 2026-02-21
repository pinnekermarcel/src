package selbststudium.arraysd;

public class Arr {
    public static void main (String[] args){

        int[][] feld = new int[10][10];
        for(int i = 0; i < feld.length; i++){
            for(int j = 0; j < feld.length; j++) {
                feld[i][j] = j +1 ;
            }
        }
        for(int i = 0; i < feld.length; i++){
            for(int j = 0; j < feld.length; j++) {
                System.out.print(feld[i][j] + "\t") ;
            }
            System.out.println();
        }

    }
}
