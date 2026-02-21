package selbststudium.klausuraufgaben.dragon;

public class Kurs {
    private String kursart;
    private int kursdauer;
    private int maxTeilnehmerzahl;
    private Mitglied[] teilnehmer;

    public Kurs(String kursart, int kursdauer, int maxTeilnehmerzahl){
        this.kursart = kursart;
        this.kursdauer = kursdauer;
        this.maxTeilnehmerzahl = maxTeilnehmerzahl;
        this.teilnehmer = new Mitglied[maxTeilnehmerzahl];

    }
    public void anmeldekurs(Mitglied neu){
        if(neu.getKursart() != null){
            System.out.println("Ist bereits in einem anderen kurs angemeldet");
            return;
        }
        for(int i = 0; i< teilnehmer.length;i++){
            if(teilnehmer[i] != null && teilnehmer[i].getMitgliedsnummer() == neu.getMitgliedsnummer()){
                System.out.println("Teilnehemr ist bereits in diesem Kurs angemeldet");
                return;
            }
        }
        for(int i = 0; i < teilnehmer.length; i++){
            if(teilnehmer[i] == null){
                teilnehmer [i] = neu;
                neu.setAktuellerkurs("Boxen");
                System.out.println("Anmeldung erfolgreich");
            }
        }
        System.out.println("Kurs ist voll");
    }
    public void abmeldeKurs(Mitglied nummer){
        for(int i = 0; i < teilnehmer.length; i++){
            if( teilnehmer[i] != null && teilnehmer[i].getMitgliedsnummer() == nummer.getMitgliedsnummer() ){
                teilnehmer[i] = null;
                nummer.setAktuellerkurs(null);
                System.out.println("Abgemeldet!");
                return;
            }
            System.out.println("MNummer nicht im Kurs gefunden!");

        }
    }
}
