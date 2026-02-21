package selbststudium.Listen;

public class Post {
    private String text;
    private String absender;
    private String empfaenger;
    private Post next;

    public Post(String text, String absender, String empfaenger){
        this.text = text;
        this.absender = absender;
        this.empfaenger = empfaenger;
        this.next = null;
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
    public void setText(String text){
        this.text = text;
    }
    public void setAbsender(String absender){
        this.absender = absender;
    }
    public void setEmpfaeneger(String empfaenger){
        this.empfaenger = empfaenger;
    }
    public Post getNext(){
        return this.next;
    }
    public void setNext(Post next){
        this.next = next;
    }
}
