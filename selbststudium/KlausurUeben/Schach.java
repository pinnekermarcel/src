package selbststudium.KlausurUeben;

public class Schach {
    private char[][] feld;

    public Schach(){
        this.feld = new char[8][8];
        init();
    }
    private void init(){//initialisierung
        for(int i = 0; i < feld.length; i++){//Zeilen
            for(int j = 0; j < feld[i].length;j++){//Spalten
                if((i + j) % 2 == 0){//Gerade oder ungerade
                    feld[i][j] = '#';
                }else{
                    feld[i][j] = '.';
                }
            }
        }
        int zeile = (int)(Math.random() * 8);//random an einer Stelle
        int spalte = (int)(Math.random() * 8);//Ebenfalls

        feld[zeile][spalte] = 'S';
    }
    public void drucke(){
        for(int i = 0; i <feld.length;i++){
            for(int j = 0; j < feld[i].length;j++){
                System.out.print(feld[i][j] + " ");
            }
            System.out.println();
        }
    }
    public void bewege(char richtung) {
        //Postition des Springers finden
        int sr = -1, sc = -1;//row & col
        for (int i = 0; i < feld.length; i++) {
            for (int j = 0; j < feld[i].length; j++) {
                if (feld[i][j] == 'S') {
                    sr = i;
                    sc = j;
                }
            }
        }
        if(sr == -1){
            return;
        }
        //Richung ->
        int dr = 0, dc = 0;//direction row & col
        if (richtung == 'w') {
            dr = -2;
            dc = 1;
        } else if (richtung == 'e') {
            dr = -2;
            dc = -1;
        } else if (richtung == 's') {
            dr = 2;
            dc = 1;
        } else if (richtung == 'd') {
            dr = 2;
            dc = -1;
        }else{
            return;
        }
        //Ziel berechen
        int nr = sr + dr;
        int nc = sc + dc;
        //Rand bedingung kann nicht über den rand gehen
        if (nr < 0 || nr >= feld.length || nc < 0 || nc >= feld[0].length) {
            return;
        }
        //altes feld zurücksetzen
        feld[sr][sc] = ((sr + sc) % 2 == 0) ? '#' : '.';
        //neues feld setzten
        feld[nr][nc] = 'S';
    }


    public static void main(String[] args){
        Schach brett = new Schach();
        brett.drucke();
    }

}
