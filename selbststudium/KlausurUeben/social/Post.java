package selbststudium.KlausurUeben.social;

public class Post {
    private String text;
    private String absender;
    private String empfaenger;
    Post next;

    public Post(String absender, String empfaenger, String text){
        this.text = text;
        this.absender = absender;
        this.empfaenger = empfaenger;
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

}
