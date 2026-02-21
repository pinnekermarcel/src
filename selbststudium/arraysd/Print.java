package selbststudium.arraysd;

public class Print {

    public static void print(int zeilen){
        for(int i = 0; i < zeilen; i++ ){
            for(int j = 0; j < zeilen; j++){

                if(i == 0 || i== zeilen -1 || j == 0|| j == zeilen -1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }

            }
            System.out.println(" ");
        }
    }
    public static void main (String[] args){
        print(4);

    }
}
