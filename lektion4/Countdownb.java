package lektion4;

public class Countdownb {
    public static void main(String [] args) throws InterruptedException {

        for ( int i = 15; i >=0; i-- )
        {
            Thread.sleep(500);
            System.out.println(i);
        }



    }
}
