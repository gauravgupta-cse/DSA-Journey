import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean isEven = number % 2 == 0;
        System.out.println(isEven);
        sc.close();
    }
}
