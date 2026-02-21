package selbststudium.KlausurUeben;

public class normalisiere {
    public static int normalisiere(char[] name){
        int count = 0;
        for(int i = 1; i < name.length - 4; i++){
            if(name[i] == '.'){
                name[i] = '_';
                count ++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        String s = ".nxt.double.p.txt";
        char[] name = s.toCharArray();
        int result = normalisiere(name);
        System.out.println(result);
        System.out.println(name);

    }
}
