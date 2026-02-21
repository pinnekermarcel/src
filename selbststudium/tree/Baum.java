package selbststudium.tree;

public class Baum {
    Knoten root;

    public Baum(Mannschaft mannschaft){
        this.root = new Knoten(mannschaft);
    }
    public Mannschaft maxTore(){
        return maxToreRek(root);
    }
    private Mannschaft maxToreRek(Knoten k){
        if(k == null){
            return null;
        }
        Mannschaft best = k.mannschaft;

        Mannschaft leftBest = maxToreRek(k.links);
        if( leftBest != null && leftBest.getTore() > best.getTore()){
            best = leftBest;
        }
        Mannschaft rightBest = maxToreRek(k.rechts);
        if(rightBest != null && rightBest.getTore() > best.getTore()){
            best = rightBest;
        }
        return best;

    }
}
