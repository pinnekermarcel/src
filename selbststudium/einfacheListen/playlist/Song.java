package selbststudium.einfacheListen.playlist;

public class Song {
    private String titel;
    private String interpret;
    private int dauer;
    Song next;

    public Song(String titel, String interpret, int dauer){
        this.titel = titel;
        this.interpret = interpret;
        this.dauer = dauer;
    }
    public String getTitel(){
        return this.titel;
    }
    public String getInterpret(){
        return this.interpret;
    }
    public int getDauer(){
        return this.dauer;
    }
    public void setTitel(String titel){
        this.titel = titel;
    }
    public void setInterpret(String interpret){
        this.interpret = interpret;
    }
    public void setDauer(int dauer){
        this.dauer = dauer;
    }

}
