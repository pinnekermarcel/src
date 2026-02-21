package selbststudium.klausuraufgaben;

public class SpaceInvaders {
    private char[][] feld;
    private int shipCol;

    public SpaceInvaders(){
        feld = new char[5][8];
        init();
    }
    private void init(){
        for(int j = 0; j < feld[0].length; j++){
            feld[0][j] = 'o';
        }
        for(int i = 1; i <= 3; i++){
            for(int j = 0; j < feld[i].length;j++){
                feld[i][j] = ' ';
            }
        }
        shipCol = (int)(Math.random()* feld[0].length);

        int lastRow =feld.length -1;
        for(int j = 0; j < feld[lastRow].length; j++){
            feld[lastRow][j] = (j == shipCol) ? 'v' : ' ';
        }
    }
}
