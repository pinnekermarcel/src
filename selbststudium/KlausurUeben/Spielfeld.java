package selbststudium.KlausurUeben;

import static java.lang.Math.random;

public class Spielfeld {
    public static void main(String[] args){
        char[][] feld = new char [6][10];
        int zufall = (int)(Math.random() * 10);

        for(int i = 0; i < feld.length; i++){
            for(int j = 0; j < feld[i].length ;j++){
                if(i == 0){
                    feld[i][j] = 'X';
                }else if(i == feld.length -1){
                    feld[i][zufall] = 'P';
                    feld[i][j] = ' ';
                }
                else{
                    feld[i][j] = ' ';
                }
            }
        }
        for(int i = 0; i < feld.length; i++){
            for(int j = 0; j < feld[i].length;j++){
               System.out.print(feld[i][j] + "\t");
            }
            System.out.println();
        }
    }
    public static void bewge(char c){

    }
}
