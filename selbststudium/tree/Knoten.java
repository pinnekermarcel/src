package selbststudium.tree;

public class Knoten {
    Mannschaft mannschaft;
    Knoten links;
    Knoten rechts;

    public Knoten(Mannschaft mannschaft){
        this.mannschaft = mannschaft;
    }
}
