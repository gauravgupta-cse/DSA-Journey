import java.util.Arrays;

public class SegregateZerosAndOnes {
    public static void main(String[] args) {
        int[] values = {
            0, 0, 1, 1, 0
        };
        int left = 0, right = values.length - 1;
        while (left < right) {
            if (values[left] == 0) left++;
            else if (values[right] == 1) right--;
            else {
                values[left] = 0;
                values[right] = 1;
                left++;
                right--;
            }
        }
        System.out.println(Arrays.toString(values));
    }
}
