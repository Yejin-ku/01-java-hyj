package ch08;

//첫달에 1원ㅇ르 받고 매달 두배씩 받을 때
public class WhileSalaryTest {
    public static void main(String[] args) {
        int month = 1;
        int salary = 1;

        while(salary < 1_0000_0000){
            salary *= 2;
            month++;
        }

        System.out.println(salary);
    }
}
