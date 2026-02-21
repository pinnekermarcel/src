package selbststudium.arraysd;

public class Arrbefüllen {
    public static void main(String[] args){
        int[][] arr = new int[3][4];
       // int value = 1;

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                arr[i][j] = (i + j) % 2;
                //value++;
            }
        }
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }

    }
}
