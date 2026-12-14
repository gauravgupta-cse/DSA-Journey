import java.util.Scanner;

public class ModifyByIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) values[i] *= 2;
            else values[i] += 10;
        }
        for (int value : values) System.out.print(value + " ");
        sc.close();
    }
}
