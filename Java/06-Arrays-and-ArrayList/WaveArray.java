import java.util.Arrays;

public class WaveArray {
    public static void main(String[] args) {
        int[] values = {
            1, 2, 3, 4, 5
        };
        for (int i = 0; i + 1 < values.length; i += 2) {
            int temp = values[i];
            values[i] = values[i + 1];
            values[i + 1] = temp;
        }
        System.out.println(Arrays.toString(values));
    }
}
