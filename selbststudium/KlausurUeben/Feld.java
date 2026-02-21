package selbststudium.KlausurUeben;

public class Feld {

    public static int vielfache(int[] arr){
        int counter = 0;
        for(int i = 0; i < arr.length;i++){
            if(arr[i] % 3 == 0){
                counter ++;
            }
        }
        return counter;
    }
}
