package selbststudium.klausuraufgaben.sitzplatz;

public class Sitzplatzreservierung {

    public char[][] erstelleSaal(int anzahlR){
        char[][] saal = new char[anzahlR][];
        for(int i = 0; i < saal.length;i++){
            saal[i] = new char[3 + i];

        }
        return saal;
    }
    public void fuelleSitze(char[][] saal){
        for(int i = 0; i< saal.length; i++){
            for(int j = 0; j < saal[i].length; j++){
                if (Math.random() < 0.5){
                    saal[i][j] = 'x';
                }else{
                    saal[i][j] = 'o';
                }
            }
        }
    }
    public void bucheSitz(char[][] saal, int rows, int cols){
        int r = rows  -1;
        int s = cols -1;

        if(r < 0 || r >= saal.length || s < 0 || s >= saal[r].length){
            System.out.println("Eingabe ist ungueltig");
            return;
        }
        if(saal[r][s] == 'o'){
            saal[r][s] = 'x';
        }else{
            System.out.print("Platz ist nciht frei");
        }
    }

    public void ausgeben(char[][] saal){
        for(int i = 0; i < saal.length; i++){
            for(int j = 0; j < saal[i].length; j++){
                System.out.print(saal[i][j]);
            }
            System.out.println();
        }

    }
}
