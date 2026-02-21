package selbststudium.Listen.buecherregal;

public class Buch {
    private String titel;
    private String autor;
    private int seiten;
    Buch next;
    Buch prev;

    public Buch(String titel, String autor, int seiten){
        this.titel = titel;
        this.autor = autor;
        this.seiten = seiten;
    }
    public String getTitel(){
        return this.titel;
    }
    public String getAutor(){
        return this.autor;
    }
    public int getSeiten(){
        return this.seiten;
    }
    public void setTitel(String titel){
        this.titel = titel;
    }
    public void setAutor(String autor){
        this.autor = autor;
    }
    public void setSeiten(int seiten){
        this.seiten = seiten;
    }
}
