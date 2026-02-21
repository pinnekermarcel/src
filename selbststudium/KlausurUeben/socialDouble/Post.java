package selbststudium.KlausurUeben.socialDouble;

public class Post {
    private String text;
    private String absender;
    private String empfaenger;
    private int zahl;
    Post next;
    Post prev;

    public Post(String absender, String empfaenger, String text, int zahl){
        this.text = text;
        this.absender = absender;
        this.empfaenger = empfaenger;
        this.zahl = zahl;
    }
    public String getText(){
        return this.text;
    }
    public String getAbsender(){
        return this.absender;
    }
    public String getEmpfaenger(){
        return this.empfaenger;
    }
    public int getZahl(){
        return this.zahl;
    }
}
