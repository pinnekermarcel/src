package selbststudium.KlausurUeben.social;

public class Timeline {
    Post start;

    public Timeline(){

    }

    public void fuegePostEin(Post neu){
        if(start == null){
            start = neu;
            return;
        }
        neu.next = start;
        start = neu;
    }

    public void gibAus(){
        if(start == null){
            System.out.println("Die Liste ist Leer!");
            return;
        }
        Post curr = start;
        while(curr != null){
            System.out.println(curr.getAbsender() + " -> " + curr.getEmpfaenger() + "\n" + curr.getText() + "\n\n");
           // System.out.println();
            curr = curr.next;
        }
    }
    public static void main (String[] args){
        Timeline t = new Timeline();
        Post a = new Post("Alice", "bob", "Gute neues Jahr!");
        Post b = new Post("Bob", "Alice", "Danke!Guten Rutsch ins neue Jahr!");
        Post c = new Post("Alice", "Bob", "Frohe weihnachten!");
        t.fuegePostEin(a);
        t.fuegePostEin(b);
        t.fuegePostEin(c);
        t.gibAus();
    }

}
