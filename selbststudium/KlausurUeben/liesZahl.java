package selbststudium.KlausurUeben;

import java.util.Scanner;

public class liesZahl {
    public static int liesZahl(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Bitte zahl:");
        String eingabe = sc.nextLine();
        char[] ch = eingabe.toCharArray();

        for(int i = 0; i < ch.length; i++){
            if(ch[i] < '0' || ch[i] > '9'){
                System.out.println("Noch mal:");
                eingabe = sc.nextLine();
            }
        }
        return Integer.valueOf(eingabe);
    }
    public static void main(String[] args){
        liesZahl();
    }

}
