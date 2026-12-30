package ch08;

public class WhileDiceTest {
    public static void main(String[] args) {
        int num = 0;
        int count = 0;

        while(num != 6){
            num = (int)(Math.random() * 6) + 1;
            count++;
            System.out.println(num);

        }

        System.out.printf("count: %d", count);
    }
}
