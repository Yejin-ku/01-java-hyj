package ch08;

public class ForSolve {
    public static void main(String[] args){
        //1~100 합계
        int sum = 0;
        for (int i=1; i <= 100; i++){
            sum += i;
        }
        System.out.println(sum);

        //1~100 홀수 합계
        sum = 0;
        for (int i = 1; i <= 50; i++){
            sum += 2 * i - 1;
        }
        /* for (int i = 1; i <= 100; i++){
            if (i%2 == 1) sum += i*/
        System.out.println(sum);

        //1~100 짝수 합계
        sum = 0;
        for (int i = 1; i <= 50; i++){
            sum += 2 * i;
        }
        /* for (int i = 1; i <= 100; i++){
            if (i%2 == 0) sum += i
             else sum += 0*/
        System.out.println(sum);
    }
}
