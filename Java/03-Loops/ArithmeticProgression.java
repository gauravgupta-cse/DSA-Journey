import java.util.Scanner;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int terms = sc.nextInt();
        for (int i = 0, value = 2; i < terms; i++, value += 3) System.out.println(value);
        sc.close();
    }
}
