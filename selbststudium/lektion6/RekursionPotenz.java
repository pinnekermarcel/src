package selbststudium.lektion6;

public class RekursionPotenz {
    public static int potenz(int basis, int exponent){
        if(exponent == 0){
            return 1;
        }else{
            return basis * potenz(basis, exponent -1);

        }

    }
    public static void main(String[] args ){
        System.out.println(potenz(5, 3));
        System.out.println(potenz(7, 0));
        System.out.println(potenz(2, 4));
    }
}
