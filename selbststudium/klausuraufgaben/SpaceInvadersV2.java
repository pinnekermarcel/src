package selbststudium.klausuraufgaben;

import java.util.Scanner;
public class SpaceInvadersV2 {
    private char[][] spielfeld;//2d-Array spielfeld

    public SpaceInvadersV2(){
        spielfeld = new char[5][8];//neues 2d-Array mit 5z. u. 8s.
        init(); //Meethode die dass spielfeld initialisiert
    }
    private void init(){
        int invader = (int)(Math.random()* 8);
        for( int i = 0; i < spielfeld.length; i++){//Zeilen
            for(int j = 0; j < spielfeld[i].length; j++){//Spalten der Zeilen
                if(i == 0){
                    spielfeld[i][j] = 'o';//
                }
                else if (i == spielfeld.length - 1) {
                    if (j == invader) {
                        spielfeld[i][invader] = 'V';
                    }
                    else {
                        spielfeld[i][j] = ' ';
                    }

                }
                else{
                    spielfeld[i][j] = ' ';
                }
            }
        }
    }
    public void bewege(char c){
        if(c != 'a' && c != 'd' ){
            return;
        }
        int row = 4;
        int col = -1;

        if(col == -1){
            return;
        }
        for(int j = 0; j < spielfeld[row].length; j++){
            if(spielfeld[row][j] == 'V') {
                col = j;
                break;
            }
        }
        if(c == 'a') {
            if (col > 0) {
                spielfeld[row][col - 1] = 'V';
                spielfeld[row][col] = ' ';
            }
        }
        if(c == 'd'){
            if(col < spielfeld[row].length-1){
                spielfeld[row][col +1] = 'V';
                spielfeld[row][col] = ' ';
            }
        }
    }
    public String toString(){
        String output = "";
        for(int i = 0; i < spielfeld.length; i++){
            for(int j = 0; j < spielfeld[i].length;j++){
                output += spielfeld[i][j] + " ";
            }
            output += "\n";
        }
        return output;
    }
    public static void main(String[] args){
        SpaceInvadersV2 sp = new SpaceInvadersV2();
        Scanner sc = new Scanner(System.in);
        boolean done = false;
        System.out.println(sp);

        while(!done){
            System.out.print("Move (a/b): ");
            char move = sc.next().charAt(0);

            sp.bewege(move);
            System.out.println(sp);
             System.out.println("Ende? (y/n): ");
             char answer = sc.next().charAt(0);

             if(answer == 'y'){
                 done = true;
             }

        }
        System.out.println("GAME OVER");
        sc.close();

    }

}
