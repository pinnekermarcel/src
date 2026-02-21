package selbststudium.klausuraufgaben;

public class Flatten {
    public int[] flatten(int[][] a){
        int total = 0;
        for(int i = 0; i< a.length;i++){
            total += a[i].length;
        }
        int[] out = new int[total];
        int k = 0;
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j <a[i].length;j++){
                out[k] = a[i][j];
                k++;
            }
        }
        return out;
    }
}
