package selbststudium.klausuraufgaben.robot;

public class Polonaise {
    Roboter start;

    public Polonaise(){

    }
    public void anhaengen(Roboter neu){
        if(start == null || neu.getGroesse() < start.getGroesse()){//Liste leer oder neu nach vorne
            neu.next = start;
            start = neu;
            return;
        }
        //Stelle suchen

        Roboter curr = start;
        while(curr.next != null && curr.next.getGroesse() < neu.getGroesse()){
            curr = curr.next;
        }
        neu.next = curr.next;
        curr.next = neu;
    }
    public void vorstellen(){
        if(start == null){
            System.out.println("Liste ist leer");
            return;
        }
        Roboter curr = start;
        while(curr != null){
            System.out.print(curr);
            curr = curr.next;
        }
    }
}
