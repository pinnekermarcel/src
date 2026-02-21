package lektion8;

public class ArgumentUebergabe {
    public static void main(String[] args){

        /*for(int i = 0; i < args.length; i++){
            System.out.println(args[i]);
        }*/


       if(args.length != 2){
           System.out.println("Es müssen genau 2 Zahlen eingegeben werden");
           return;
       } else {
           int a = Integer.valueOf(args[0]);
           int b  = Integer.valueOf(args[1]);
           int ergebnis = a * b;
           System.out.println("Ergebnis: " + ergebnis);

       }






    }

}
