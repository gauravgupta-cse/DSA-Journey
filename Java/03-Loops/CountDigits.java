import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int value = Math.abs(number), count = value == 0 ? 1 : 0;
        while (value != 0) {
            count++;
            value /= 10;
        }
        System.out.println(count);
        sc.close();
    }
}
