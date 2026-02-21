package selbststudium.KlausurUeben;

public class Onlineshop {
    public static char[] wandleUmInCents(String euro){
        String ohneKomma = euro.replace(",", "");
        //return euroNeu;
        char[] ch = ohneKomma.toCharArray();

        int start = 0;
        while(start < ch.length && ch[start] == '0'){
            start++;
        }
        if(start == ch.length){
            return new char[] {'0'};
        }
        char[] neu = new char[ch.length - start];
        for(int i = 0; i < neu.length;i++){
            neu[i] = ch[start + i];
        }
        return neu;

    }
    public static void main(String[] args){
        String euro = "0,90";
        char[] res = wandleUmInCents(euro);
        System.out.println(new String(res));
    }

}
