import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int value = Math.abs(number), sum = 0;
        while (value != 0) {
            sum += value % 10;
            value /= 10;
        }
        System.out.println(sum);
        sc.close();
    }
}
