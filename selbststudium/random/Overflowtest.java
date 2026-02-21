package selbststudium.random;

public class Overflowtest {
    public static void main (String [] args){
        byte b = 127;
        b = (byte)( b+1);
        System.out.println(b);



    }
}
