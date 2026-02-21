package lektion12;

public class Lottoliste {

        Knoten start;
        final int MAX = 49;

        public Lottoliste(){
            //1 -> 2 -> 3 -> 49
            Knoten tmp = null;
            for(int i = 0; i <= 49; i++){
                Knoten kugel = new Knoten(i);
                if(i == 1){
                    this.start = kugel;
                }else{
                    tmp.next = kugel;
                }


                tmp = kugel;
            }

        }
        public int[] sechsAusNeunundvierzig(){
            int[] gezogen = new int[6];

            for(int i = 0; i<6;i++){
                //pos ermitteln
               int position = (int)(Math.random() * (MAX-i) + 1);//[0;1[
                int zahlGezogen = zieheKugel(position);
                gezogen[i] = zahlGezogen;
                print();
            }


            return gezogen;
        }
        private int zieheKugel(int position){
            int i = 1;
            Knoten tmp = this.start;
            Knoten toDelete = null;
            while(tmp != null){
                if(i == position-1){
                     toDelete = tmp.next;
                    tmp.next = toDelete.next;//tmp.next.next
                }else if(position == 1){
                    //neuer start
                    toDelete = tmp;
                    this.start = toDelete.next;
                }
                tmp = tmp.next;
                i++;
            }
            return toDelete.zahl;
        }

        public void print(){
            Knoten tmp = this.start;
            while(tmp != null){

                System.out.println(tmp.zahl + " ");
                tmp = tmp.next;
            }
            System.out.println();
        }
    public static void main(String[] args){
        Lottoliste lottoliste = new Lottoliste();
        lottoliste.print();
        int[] gezogen = lottoliste.sechsAusNeunundvierzig();


    }

}
