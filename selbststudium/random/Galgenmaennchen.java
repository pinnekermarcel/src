package selbststudium.random;
import java.util.Scanner;
public class Galgenmaennchen {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String wort = "java";//Wort zu erraten
        char[] status = new char[wort.length()];

        for (int i = 0; i < status.length; i++) {
            status[i] = '_';
        }
        int fehler = 0;
        int maxFehler = 10;

        while(true) {

            System.out.println(status);


            System.out.println("Bitte einen Buchstaben raten");
            char buchstabe = scanner.next().charAt(0);

            boolean treffer = false;

            for (int i = 0; i < wort.length(); i++) {
                if (wort.charAt(i) == buchstabe) {
                    status[i] = buchstabe;
                    treffer = true;
                }
            }

            if (!treffer) {
                fehler++;
                System.out.println("Falsch! Fehler: " + fehler);
            }

            boolean gewonnen = true;
            for (int i = 0; i < status.length; i++) {
                if (status[i] == '_')
                {
                    gewonnen = false;
                    break;
                }
            }
            if (gewonnen) {
                System.out.println("Du hast gewonnen!");
                System.out.println("Das Wort war: " + wort);
                break;
            }

            if (fehler == maxFehler) {

                System.out.println("Du hast verloren");
                System.out.println("Das Wort war: " + wort);
                break;
            }
        }











    }
}
