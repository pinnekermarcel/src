package selbststudium.stringChar;

public class countChar {
    public static int countChar(String s, char target){
        int count = 0;

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == target){
                count ++;
            }
        }
        return count;
    }

    public static void main(String[] args){
        System.out.println(countChar("Seeeeeeeeeeee", 'e'));
        System.out.println(countChar("I love Peanutbuttercup ice cream", 'u'));
    }
}
