package selbststudium.KlausurUeben.socialDouble;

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
    public void fuegeEndeEin(Post neu){
        if(start == null){
            start = neu;
            return;
        }
        Post curr = start;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = neu;
        neu.prev = curr;
    }
    public void fuegeMittenein(Post neu){
        if(start == null){
            start = neu;
            return;
        }
        if(neu.getZahl() < start.getZahl() ){
            neu.next = start;
            //neu.prev = null;
            start.prev = neu;
            start = neu;
            return;
        }
        Post curr = start;
        while(curr.next != null && curr.next.getZahl() < neu.getZahl() ){
            curr = curr.next;
        }
        neu.next = curr.next;
        neu.prev = curr;

        if(neu.next != null){
            curr.next.prev = neu;
        }
        curr.next = neu;

    }
    public void loeschen(Post x){
        if(start == null){
            System.out.println("schw");
            return;
        }
        Post curr = start;
        while(curr != null && curr.getZahl() != x.getZahl()){
            curr = curr.next;
        }
        if(curr == null){
            System.out.println("Nicht gefunden!");
            return;
        }
        if(curr.prev == null){
            start = curr.next;
           if(start != null) {
               start.prev = null;
           }
           return;
        }
        curr.prev.next = curr.next;

        if (curr.next != null){
            curr.next.prev = curr.prev;
        }

    }

    public void gibAus(){
        if(start == null){
            System.out.println("Die Liste ist Leer!");
            return;
        }
        Post curr = start;
        while(curr != null){
            System.out.println(curr.getAbsender() + " -> " + curr.getEmpfaenger() + "\n" + curr.getText() + " -> " + curr.getZahl() +"\n\n");
            // System.out.println();
            curr = curr.next;
        }
    }
    public static void main (String[] args){
        Timeline t = new Timeline();
        Post a = new Post("Alice", "bob", "Gute neues Jahr!", 5);
        Post b = new Post("Bob", "Alice", "Danke!Guten Rutsch ins neue Jahr!", 3);
       Post c = new Post("Alice", "Bob", "Frohe weihnachten!", 1);
        t.fuegePostEin(a);
        t.fuegePostEin(b);
        t.fuegePostEin(c);
        Post d = new Post("M", "s","schw", 4);
        t.fuegeMittenein(d);
        Post e = new Post("Mini", "Lui", "hi", 7);
        t.fuegePostEin(e);

        t.loeschen(e);
        t.gibAus();
    }
}
