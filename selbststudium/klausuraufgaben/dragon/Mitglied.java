package selbststudium.klausuraufgaben.dragon;

public class Mitglied {
    private int mitgliedsnummer;
    private String kursart;
    private int kursdauer;
    private String aktuellerKurs;

    public Mitglied(int mitgliedsnummer, String kursart, int kursdauer, String aktuellerKurs){
        this.mitgliedsnummer = mitgliedsnummer;
        this.kursart = kursart;
        this.kursdauer = kursdauer;
        this.aktuellerKurs = aktuellerKurs;
    }
    public int getMitgliedsnummer(){
        return this.mitgliedsnummer;
    }
    public String getKursart(){
        return this.kursart;
    }
    public int getKursdauer(){
        return this.kursdauer;
    }
    public void setMitgliedsnummer(int mitgliesdsnummer){
        this.mitgliedsnummer = mitgliedsnummer;
    }
    public void setKursart(String kursart){
        this.kursart = kursart;
    }
    public String getAktuellerkurs(){
        return this.aktuellerKurs;
    }
    public void setAktuellerkurs(String aktuellerKurs){
        this.aktuellerKurs = aktuellerKurs;
    }
}
