package selbststudium.klausuraufgaben;

public class Ersetzen {
    public static int ersetzeBindestrich(char[] ch){

        int count = 0;
        for(int i = 0; i < ch.length - 3; i++){
            if(ch[i] == '-' ){
                ch[i] = '_';
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        String s = "PROD-2023-ALPHA-01";
        char[] ch = s.toCharArray();
        int result = ersetzeBindestrich(ch);
        System.out.println(result);
    }
}
