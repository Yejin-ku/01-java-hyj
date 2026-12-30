package ch08;

public class ForSumTest {
    public static void main(String[] args) {
        System.out.println("===for문으로 1~10 합계 구하기===");

        int sum = 0;
        for (int i = 1; i <= 10; i++){  //변수 선언시 같은 타입이면 여러개 선언 가능
            sum += i;
        }

        System.out.println("1부터 1-까지의 합: " + sum);
    }
}
