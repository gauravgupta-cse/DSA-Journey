import java.util.Scanner;

public class IntegerCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double number = sc.nextDouble();
        if (number == Math.floor(number)) System.out.println("It is an integer");
        else System.out.println("It is not an integer");
        sc.close();
    }
}
