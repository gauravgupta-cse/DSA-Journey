import java.util.Arrays;

public class BuiltInArraySort {
    public static void main(String[] args) {
        int[] values = {
            4, 1, 4, 5
        };
        System.out.println(Arrays.toString(values));
        Arrays.sort(values);
        System.out.println(Arrays.toString(values));
    }
}
