package selbststudium.klausuraufgaben;

public class aufgabe1 {
    public static int ersetze( char[] dateiname ){
        int n = dateiname.length;
        int schutzindex = n -4;
        int counter = 0;

        for(int i = 0; i < n ; i++){
            if(dateiname[i] =='.' && i != schutzindex){
                dateiname[i] = '_';
                counter++;

            }

        }
        return counter;
    }
    public static void main(String[] args){
        String s = "Gra.phik.Init.Datei.ini";
        char[] arr = s.toCharArray();
        int anzahl = ersetze(arr);
        System.out.println(new String(arr));

    }
}
