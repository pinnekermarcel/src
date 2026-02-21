package selbststudium.KlausurUeben;

public class Passwort {
    private String passwort;

    public Passwort(String passwort){
        if(alsPWgeeignet(passwort)){
            this.passwort = passwort;
        }else{
            this.passwort = null;
        }
    }
    public boolean alsPWgeeignet(String s) {
        char[] c = s.toCharArray();
        int countUpper = 0;
        int countLower = 0;
        int countDigit = 0;
        for (int i = 0; i < c.length; i++) {
            if (c.length < 8) {
                return false;
            }
            if (c[i] >= 'A' && c[i] <= 'Z') {
                countUpper++;
            }
            if (c[i] >= 'a' && c[i] <= 'z') {
                countLower++;
            }
            if (c[i] >= '0' && c[i] <= '9') {
                countDigit++;
            }
        }
        if (countUpper >= 2 && countLower >= 2 && countDigit >= 2) {
            return true;
        } else {
            return false;
        }
    }
    public boolean pwAendern(String neu){
       if(this.passwort == null){
           return false;
       }
        if(!alsPWgeeignet(neu)) {
            return false;
        }

        char altErstes = this.passwort.charAt(0);
        char altLetztes = this.passwort.charAt(this.passwort.length() -1);

        char neuErstes = neu.charAt(0);
        char neuLetztes = neu.charAt(neu.length() - 1);
        if (altErstes != neuErstes && altLetztes != neuLetztes){
            passwort = neu;
            return true;
        }
        return false;
    }
    public String toString(){
        if (this.passwort == null) {
            return " Kein gültiges PW!";
        }
        String sterne = "";
        for(int i = 0; i < passwort.length();i++){
            sterne += "*";
        }
        return sterne;
    }

}
