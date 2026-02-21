package selbststudium.klausuraufgaben;

public class Ersetze {

    public static int ersetzte(char[] dateiname){

        int count = 0;
        for(int i = 0; i < dateiname.length - 4; i++){
            if ( dateiname[i] == '.'){
                dateiname[i] = '_';
                count ++;
            }
        }
        return count;

    }
    public static void main(String[] args){
        String dateiname = "Datei.schw.sk.txt";
        char[] a = dateiname.toCharArray();
        int anzahl = ersetzte(a);
        System.out.println(anzahl);
    }
}
