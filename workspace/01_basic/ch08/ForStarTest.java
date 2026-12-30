package ch08;

public class ForStarTest {
    public static void main(String[] args){

    }


    static void star1(){
        /*
         *****
         *****
         *****
         *****
         *****
         */
        for(int i = 0; i<5; i++){
            for (int j = 0; j <5; j++){
                System.out.println("*");
            }
        }
    }

    static void star2(){
        // *
        // **
        // ***
        // ****
        // *****
        for(int i = 0; i<5; i++){
            for (int j = 0; j < i+1; j++){
                System.out.println("*");
            }
        }
    }
}
