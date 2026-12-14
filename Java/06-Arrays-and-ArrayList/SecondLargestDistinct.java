import java.util.Scanner;

public class SecondLargestDistinct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        Integer largest = null, secondLargest = null;
        for (int value : values) {
            if (largest == null || value > largest) {
                if (largest == null || value != largest) secondLargest = largest;
                largest = value;
            }
            else if (value != largest && (secondLargest == null || value > secondLargest)) secondLargest = value;
        }
        if (secondLargest == null) System.out.println("No distinct second-largest value");
        else System.out.println(secondLargest);
        sc.close();
    }
}
