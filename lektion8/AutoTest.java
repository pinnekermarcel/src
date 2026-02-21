package lektion8;

public class AutoTest {
    public static void main(String[] args) {
        Auto a1 = new Auto("BMW M3", 2993, "SChwarz", 510, 2021);
        Auto a2 = new Auto("Audi Rs6", 3996, "Grau", 600, 2020);
        Auto a3 = new Auto("Mazda MX-5", 1998, "Rot", 184, 2019);
        Auto[] autos = {a1, a2, a3};

        Auto max = autos[0];
        for(int i = 0; i < autos.length; i++){
            if (autos[i].gethubraumCcm() > max.gethubraumCcm()){
                max = autos[i];
            }
        }
        System.out.println("Auto mit dem größten Hubraum: ");
        System.out.println(max);
    }

}