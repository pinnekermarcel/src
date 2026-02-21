package lektion4;

public class primzahlenMI {
    public static void main(String[] args){
        int obergrenze = 1000;
        for(int zahl = 1; zahl <= 1000; zahl++)
        {
            boolean result = false;

            if(zahl == 1) {
                result = true;
            } else {
                for(int i = 2; i < Math.sqrt(zahl); i++)
                {
                    if(zahl % i == 0)
                    {
                        result = false;
                        break;
                    } else {
                        result = true;
                    }
                }

                if(!result) // if(result == false)
                {
                    System.out.println(zahl + " ist ein Primzahl");
                }
            }
        }












    }
}
