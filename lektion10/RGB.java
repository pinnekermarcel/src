package lektion10;

public class RGB {
    int rot;
    int gruen;
    int blau;

    public static boolean gueltigerFarbwert (int value){
        return value >= 0 && value <= 255;
    }

    public RGB (int rot, int gruen, int blau){
        if (gueltigerFarbwert(rot) && gueltigerFarbwert(gruen) && gueltigerFarbwert(blau)){
            this.rot =rot;
            this.gruen = gruen;
            this.blau = blau;

        }else{
            // toDo
        }
    }
    public void toKonsole(){
        System.out.println("(" +  this.rot + " , " + this.gruen + " , " + this.blau + " ) ");
    }
    public static void main (String[] args){
        RGB rgb = new RGB (255, 127, 255);
        System.out.println(rgb.gueltigerFarbwert(255));
        rgb.toKonsole();
    }
}
