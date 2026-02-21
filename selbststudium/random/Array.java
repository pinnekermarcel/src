package selbststudium.random;

public class Array {
    public static void main(String[] args) {

        int[] numbers = new int[1000];
        for (int  i=0; i <= numbers.length; i++){
            numbers[i] = i * i;
            System.out.println(numbers[i]);
        }
     //   System.out.println(numbers[i]);
    }
}
