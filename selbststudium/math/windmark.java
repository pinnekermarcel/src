package selbststudium.math;

public class windmark {
    public static double promille(double alkoholGramm, double gewichtKg, char geschlecht){
        double r = 0.0;
        if(geschlecht == 'm'){
            r = 0.65;

        }else if(geschlecht == 'w' ){
             r = 0.55;
        }else if(geschlecht == 'j'){
             r = 0.50;
        }else{
            System.out.println("Ungültiges geschlecht");
            return -1;
        }
        return  alkoholGramm / (gewichtKg * r);
    }
    public static void main(String[] args){
        double result = promille(40.0, 85.0, 'm');
        System.out.println(result);
    }
}
