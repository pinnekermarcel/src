package selbststudium.stringChar;

public class StringA2 {
    public static int lastIndexOf( String s, char target){
        for(int i = s.length() -1; i >= 0; i-- ){
            if(s.charAt(i) == target){
                return i;
            }
        }
        return - 1;
    }
    public static void main(String[] args){
        System.out.println(lastIndexOf("Bread", 'a'));
        System.out.println(lastIndexOf("I love burgers", 'r'));
    }
}
