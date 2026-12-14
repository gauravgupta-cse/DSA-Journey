import java.util.Scanner;

public class FindMaximumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array must contain at least one element");
            sc.close();
            return;
        }
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        int maximum = values[0];
        for (int i = 1; i < n; i++) if (values[i] > maximum) maximum = values[i];
        System.out.println(maximum);
        sc.close();
    }
}
