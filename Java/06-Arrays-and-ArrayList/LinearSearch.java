import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        int target = sc.nextInt(), index = -1;
        for (int i = 0; i < n; i++) if (values[i] == target) {
            index = i;
            break;
        }
        if (index >= 0) System.out.println("Found at index " + index);
        else System.out.println("Not found");
        sc.close();
    }
}
