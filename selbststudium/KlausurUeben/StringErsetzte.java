package selbststudium.KlausurUeben;

public class StringErsetzte {
    public static int ersetzte(char[] a){
        int count = 0;
        for(int i = 0; i < a.length - 4;i++ ){
            if(a[i] == '.'){
                a[i] = '_';
                count ++;
            }
        }
        return count;

    }
    public static void main(String[] args){
        String s = "Endlich.habe.ich.txt";
        char[] a = s.toCharArray();
        int anzahl = ersetzte(a);
        System.out.println(anzahl);
        ersetzte(a);
        System.out.println(new String(a));

    }
}
