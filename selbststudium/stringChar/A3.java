package selbststudium.stringChar;

public class A3 {
    public static boolean isAllLowercase(String s){
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch >= 'A' && ch <= 'Z' ){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        System.out.println(isAllLowercase("pookie!"));
    }
}
