package lektion6;

public class Fakultät {
    public static long fak (int n)
    {
        if (n == 0) return 1;
        return n * fak(n - 1);


    }
    public static void main(String[] args){
        long fak = fak( 7);
        System.out.println(fak);




    }



}

