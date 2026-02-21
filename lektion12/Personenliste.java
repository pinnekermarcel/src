package lektion12;

public class Personenliste {
    private Personenknoten start;

    public Personenliste(){
        start = null;
    }
    public void sortEinfuegen(Personenknoten neu){
        if(start == null){
            start = neu;
            return;
        }
        if(neu.getAlter() <= start.getAlter()){//wenn neus alter <= startalter//vorne einf.
            neu.setNext(start);//neu vor in liste, zeigt auf(start)
            neu.setPrev(null);//wird der neue erste knoten (kein vorgänger)
            start.setPrev(neu);//doppellink neu <-> start
            start = neu;//kopfzeiger aktualisiert // start zeigt auf neu
            return;//fertig
        }
        Personenknoten curr = start;
        Personenknoten prevNode = curr.getPrev();//um prev testen
        while( (curr != null) && !(curr.getAlter() <= neu.getAlter()) ){// nicht null & alter//z.b 9 -> (10)-> 11
            prevNode.setNext(neu);//prev:9 setNext:10
            curr.setPrev(neu);//curr:11 setPrev 10(neu)
            neu.setNext(curr);//neu(10)setNext(11)
            neu.setPrev(prevNode);//setPrev(9)=preNode neu(10)
        }
        Personenknoten last = start;
        while(last.getNext() != null){
            last = last.getNext();//last ist vorletztes
        }
        last.setNext(neu); //last(9) setNext(10
        neu.setPrev(last); //Neu(10 setPrev(9
        neu.setNext(null);//neu(10 setNeext -> setNext(null
    }
    public Personenknoten suchen(String name){
        if(start == null){
            System.out.println("Liste ist leer!");
            return null;
        }
        Personenknoten curr = start;

        while(curr != null && !(curr.getNachname().equals(name))){
            curr = curr.getNext();
        }
        if(curr == null){
            System.out.println("Der Name ist nicht in der Liste!");
            return curr;
        }
        System.out.println("Name: " + curr.getNachname());
        return curr;
    }
    public void ausgeben(){
        Personenknoten curr = start;
        Personenknoten last = null;
        while(curr != null ){
            System.out.print(curr.getNachname() + " -> ");
            last = curr;
            curr = curr.getNext();
        }
        System.out.println("null");
        curr = last;
        while (curr != null) {
            System.out.print(curr.getNachname() + " -> ");
            curr = curr.getPrev();
        }
        System.out.print("null");
    }
    public boolean loeschen(String s){
        if(start == null){//Leer
            System.out.println("Liste ist leer!");
            return false;
        }
        Personenknoten curr = start;//curr zum laufen

        while(curr != null && !(curr.getNachname().equals(s))){//suchen
            curr = curr.getNext();
        }
        //neu verniden oder == start
        if(curr == null){//ende erreicht nix passiert
            System.out.println("nicht in der Liste!");
            return false;
        }
        Personenknoten prev = curr.getPrev();//curr kann man nicht verbinden
        Personenknoten next = curr.getNext();//um Prev mit next zu verbunden
        if(prev != null){//nicht anfang
            prev.setNext(next);//verbinden
        }else{//sonst
            start = next;//curr war erste
        }
        if(next != null){
            next.setPrev(prev);
        }
        curr.setPrev(null);
        curr.setNext(null);
        return true;
    }
    public static void main(String[] args){
        Personenliste pl = new Personenliste();
        Personenknoten p1 = new Personenknoten(12,"Ivanov");
        Personenknoten p2 = new Personenknoten(16, "Schaeffer");
        Personenknoten p3 = new Personenknoten(18, "Fischer");
        Personenknoten p4 = new Personenknoten(20, "Vogel");
        Personenknoten p5 = new Personenknoten(30, "Jaeger");
        pl.sortEinfuegen(p1);
        pl.sortEinfuegen(p2);
        pl.sortEinfuegen(p3);
        pl.sortEinfuegen(p4);
        pl.sortEinfuegen(p5);
        pl.ausgeben();
        pl.loeschen("Jaeger");
        pl.ausgeben();

    }

}
