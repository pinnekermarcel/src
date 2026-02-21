package selbststudium.Listen.buecherregal;

public class Regal {
    Buch start;
    public Regal(){

    }
    public void addLast(Buch neu){
        if(start == null){
            start = neu;
            neu.prev = null;
            neu.next = null;
            return;
        }
        Buch curr = start;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = neu;
        neu.prev = curr;
        neu.next = null;
    }
    public boolean removeFirstByAuthor(String autor){
        if(start == null){
            System.out.println("Liste ist Leer!");
            return false;
        }

        Buch curr =start;//laufe durch
        while(curr.next != null && !curr.getAutor().equals(autor)){
            curr = curr.next;
        }
        if (curr == null){//curr = null und kein ergebnis
            return false;
        }
        if(curr == start) {//1 element
            start = start.next;
            if (start != null) {
                start.prev = null;
                return true;
            }
        }
        //Treffer mitte oder ende A B C
        curr.prev.next = curr.next;//letztes Element -> null
        if (curr.next != null){//Mitte
            curr.next.prev = curr.prev; //siehe AB
        }
        return true;
    }
    public void ausgeben(){
        if(start == null){
            System.out.print("Regal ist Leer");
            return;
        }
        Buch curr = start;
        while(curr != null){
            System.out.println(curr.getTitel() + " | " + curr.getAutor() + " | " + curr.getSeiten() + ".");
            curr = curr.next;
        }
    }
    public void ausgebenR(){
        if(start == null){
            System.out.println("Liste ist leer!");
            return;
        }
        Buch curr = start;
        while(curr.next != null){
            curr = curr.next;
        }
        while(curr != null){
            System.out.println(curr.getTitel());
            curr = curr.prev;
        }
    }

    public static void main(String[] args){
        Regal r = new Regal();//Regal anlegen
        //Bücher anlegen
        Buch a = new Buch("Clean", "Robert", 464);
        Buch b = new Buch("Java", "Max", 200);
        Buch c = new Buch("Agile", "Martin", 300);
        //Bücher einfügen
        r.addLast(a);
        r.addLast(b);
        r.addLast(c);
        //R
        r.ausgebenR();
        //Ausgabe
        r.ausgeben();
        //entferne 1
        r.removeFirstByAuthor("Robert");
        //ausgabe
        r.ausgeben();
    }
}
