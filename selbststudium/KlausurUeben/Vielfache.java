package selbststudium.KlausurUeben;

public class Vielfache {
    public static int vielfache(int[] arr){
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 3 == 0){
                count ++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        int[] arr = {2, -4, -6, 8};
        int result = vielfache(arr);
        System.out.println(result);


    }
}
