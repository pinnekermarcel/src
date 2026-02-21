package selbststudium.einfacheListen;

public class Fahrtstrecke {
    Zielort start;

    public Fahrtstrecke(){
      // start = null;//unnötig
    }
     public void einfuegen(Zielort neu){
        /*if(neu == null){//erstes element
            return;
        }*/
        if( start == null){// wenn liste leer
            start = neu;//setzten start
            return;
        }else{//liste nicht leer
            Zielort curr = start;// Knoten einfuegen
            while(curr.next != null){//durch die liste solange nicht null
                curr = curr.next;
            }
            curr.next = neu;
        }
     }
     public int gesamtStrecke(){
        int sum = 0;

        Zielort curr = start;
        while(curr != null){
            sum += curr.getDistanz();
            curr = curr.next;
        }
        return sum;
     }
    /* public void ausgeben(){
        Zielort curr = start;
        while(curr != null){
            System.out.print("City: " + curr + " -> " );
            curr = curr.getNext();
        }
        System.out.println("null");
     }
     public void loeschen(String gesucht){
        if(start == null){
            System.out.println("LEERE LSITE!");
        }
        if(start.getName().equals(gesucht) ){//erstes element
            start = start.getNext();//erstes element wird geskippt
            return;
        }
        Zielort prev = start;
        Zielort curr = start.getNext();
        while(curr != null && !curr.getName().equals(gesucht)){
            prev = curr;
            curr = curr.getNext();
        }
        if(curr == null){
            System.out.print("nichts gefunden!");
        }
        prev.setNext(curr.getNext());
     }*/
     public static void main(String[] args){
        Fahrtstrecke f1 = new Fahrtstrecke();
        Zielort a = new Zielort("Wuerzburg", 0 );
        Zielort b = new Zielort("Kitzingen", 19);
        Zielort c = new Zielort("Nuernberg", 90);

        f1.einfuegen(a);
        f1.einfuegen(b);
        f1.einfuegen(c);

        //int km = f1.gesamtStrecke();
        //System.out.println("Gesamtstrecke: " + km + " km");
         System.out.println("Gesamtstrecke: " + f1.gesamtStrecke() + " km");
         /*f1.ausgeben();
         f1.loeschen("Kitzingen");
         f1.ausgeben();
         f1.loeschen("Wuerzburg");
         f1.ausgeben();*/

     }


}
