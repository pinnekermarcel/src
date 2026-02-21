package selbststudium.klausuraufgaben.onlineShop;

public class Artikel {
    private String name;
    private int bestellnummer;
    public Artikel(String name, int bestellnummer){
        this.name = name;
        this.bestellnummer = bestellnummer;
    }
    public String getName(){
        return this.name;
    }
    public int getBestellnummer(){
        return this.bestellnummer;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setBestellnummer(int bestellnummer){
        this.bestellnummer = bestellnummer;
    }


}
