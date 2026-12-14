import java.util.Scanner;

public class ArrayInputAndTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] values = new int[3];
        for (int i = 0; i < values.length; i++) values[i] = sc.nextInt();
        for (int value : values) System.out.print(value * value + " ");
        sc.close();
    }
}
