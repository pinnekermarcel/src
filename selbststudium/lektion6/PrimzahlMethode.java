package selbststudium.lektion6;

public class PrimzahlMethode {
    public static boolean isPrime (int x){
        if (x <= 1) {
            return false;
        }

        for(int i = 2; i < x-1; i++) {

            if(x % i == 0){
                return false;
            }

        }return true;
    }
    public static void main(String[] args){
        boolean result = isPrime(5);
        if(result){
            System.out.println("true");
        }else {
            System.out.println("false");
        }
    }

}
