package selbststudium.einfacheListen.playlist;

public class Playlist {
    Song start;
    public Playlist(){

    }

    public void addLast(Song neu){
        if(start == null){
            start = neu;
            return;
        }
        Song curr = start;
        while(curr.next != null ){
            curr = curr.next;
        }
        curr.next = neu;
    }

    public boolean returnByTitel(String titel){
        if(start == null){
            System.out.println("Die Liste ist leer!");
            return false;
        }if(start.getTitel().equals(titel)){//Erstes element
            start = start.next;
            return true;
        }
        Song curr = start;

        while(curr.next != null && !curr.getTitel().equals(titel)){
            curr = curr.next;
        }

        if(curr.next == null){
            System.out.println("Song nicht in der Liste vorhanden");
            return false;
        }
        curr.next = curr.next.next;
        return true;
    }
    public void ausgeben(){
        if(start == null){
            System.out.println("Liste ist leer!");
        }
        Song curr = start;
        while(curr != null){
            System.out.println(curr.getTitel() + " - " + curr.getDauer()+ " s " + " - "+ curr.getInterpret());
            curr = curr.next;
        }
        return;
    }
    public static void main(String[] args){
        Playlist marci = new Playlist();
        Song a = new Song("Mary", "Mj", 120);
        Song b = new Song("Magic", "DX", 160);
        marci.addLast(a);
        marci.addLast(b);
        marci.ausgeben();

    }
}
