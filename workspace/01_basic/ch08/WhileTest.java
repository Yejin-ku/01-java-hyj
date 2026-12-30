package ch08;

public class WhileTest {
    public static void main(String[] args) {
        int i = 1;
        int num = 5;
        int sum = 0;

       /*
        sum = sum + i;

        System.out.printf("i: %d, sum: %d\n", i, sum);
        i++;

        sum = sum + i;
        System.out.printf("i: %d, sum: %d\n", i, sum);
        i++;

        sum = sum + i;
        System.out.printf("i: %d, sum: %d\n", i, sum);
        i++;

        sum = sum + i;
        System.out.printf("i: %d, sum: %d\n", i, sum);
        i++;

        sum = sum + i;
        System.out.printf("i: %d, sum: %d\n", i, sum);
        i++;
        */

        while (i <= num) {
            sum += i;
            System.out.printf("i: %d, sum: %d\n", i, sum);
            i++;
        }

        System.out.printf("%d부터 %d까지의 합계: %d", i, num, sum);

    }
}
