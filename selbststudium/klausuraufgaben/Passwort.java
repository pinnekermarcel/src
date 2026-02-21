package selbststudium.klausuraufgaben;

public class Passwort {
    private String zeichenkette;

    public Passwort(String zeichenkette){
        if(alsPWgeeignet(zeichenkette)){
            this.zeichenkette = zeichenkette;
        }else{
            this.zeichenkette = null;
        }

    }
    private boolean alsPWgeeignet(String s){
        char[] ch = s.toCharArray();
        if(ch.length < 8){
            ch = null;
            return false;
        }
        int countGB = 0;
        int countKB = 0;
        int countZ = 0;

        for(int i = 0; i < ch.length; i++){
            char c = ch[i];
            if(c >= 'A' || c <= 'Z' ){
                countGB++;
            }else if(c >= 'a' || c <= 'z'){
                countKB++;
            }else if(c >= 1 || c <= 9){
                countZ++;
            }
        }

        return countGB >= 2 && countKB >=2 && countZ >=2;
    }
    public boolean pwAendern(String neu){
        if(zeichenkette == null){
            System.out.println("Ändern nicht möglich!");
            return false;
        }
        if(neu.charAt(0) == zeichenkette.charAt(0)){
            return false;
        }else if(neu.charAt(neu.length() -1)== zeichenkette.charAt(zeichenkette.length() -1)){
            return false;
        }
        this.zeichenkette = neu;
        return true;
    }
    public String toString(){
        if(zeichenkette == null){
            System.out.println("Kein gültiges Passwort!");
        }
        String masked = "";
        for(int i = 0; i < zeichenkette.length();i++){
            masked += "*";
        }
        return masked;

    }


}
