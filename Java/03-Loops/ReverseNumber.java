import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int value = Math.abs(number), reversed = 0;
        while (value != 0) {
            reversed = reversed * 10 + value % 10;
            value /= 10;
        }
        System.out.println(number < 0 ? -reversed : reversed);
        sc.close();
    }
}
