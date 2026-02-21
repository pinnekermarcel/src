package selbststudium.Listen;

public class Timeline {
    private Post start;

    public Timeline(){
        start = null;
    }
    public  void fuegePostEin(Post neu){
        if(start == null){
            start = neu;
            return;
        }
        neu.setNext(start);
        start = neu;
    }
    public void gibAus(){
        if(start == null){
            System.out.println("Liste ist leer!");
            return;
        }
        Post curr = start;
        while(curr != null){
            System.out.println(curr.getAbsender() + " -> " + curr.getEmpfaenger() + "\n" + curr.getText());
            curr = curr.getNext();
        }
        System.out.println();
        return;
    }
    public static void main(String[] args){
        Timeline tl = new Timeline();
        Post p1 = new Post("Gutes neues Jahr!", "Alice", "Bob");
        Post p2 = new Post("danke! dir auch!", "Bob", "Alice");
        Post p3 = new Post("Frohe Weihanchten!", "Alice", "Bob");

        tl.fuegePostEin(p1);
        tl.fuegePostEin(p2);
        tl.fuegePostEin(p3);
        tl.gibAus();
    }
}
