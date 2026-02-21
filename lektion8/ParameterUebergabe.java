package lektion8;

public class ParameterUebergabe {
    public static void main(String[] args){
        String operator = args[args.length -  1]; // Operator+/-
        int ergebnis = Integer.valueOf(args[0]);

        if (operator.equals("+")) {

            for (int i = 0; i < args.length - 1; i++) {// läuft von index 0 bis zur Vorletzten Zahl
                ergebnis = ergebnis + Integer.valueOf(args[i]);

            }
        } else if (operator.equals("-")) {
                for (int i = 0; i < args.length - 1; i++) {// läuft von index 0 bis zur Vorletzten Zahl
                    ergebnis = ergebnis - Integer.valueOf(args[i]);

                }
            } else {
             System.out.println("ungültiger Operator");
             return;
            }

        System.out.println(ergebnis);





    }
}
