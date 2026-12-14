import java.util.Scanner;

public class FactorialCombinations {
    public static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) result *= i;
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), r = sc.nextInt();
        if (n < 0 || r < 0 || r > n) {
            System.out.println("Require n >= r >= 0");
        }
        else {
            long nCr = factorial(n) / (factorial(r) * factorial(n - r));
            long nPr = factorial(n) / factorial(n - r);
            System.out.println("nCr = " + nCr);
            System.out.println("nPr = " + nPr);
        }
        sc.close();
    }
}
