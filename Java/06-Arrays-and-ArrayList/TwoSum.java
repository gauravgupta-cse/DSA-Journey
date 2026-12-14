import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        int target = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n && !found; i++) for (int j = i + 1; j < n; j++) if (values[i] + values[j] == target) {
            System.out.println("Indices: " + i + ", " + j);
            found = true;
            break;
        }
        if (!found) System.out.println("No pair found");
        sc.close();
    }
}
