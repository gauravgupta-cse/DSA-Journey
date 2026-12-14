import java.util.Arrays;

public class ShallowAndDeepCopy {
    public static void main(String[] args) {
        int[] original = {
            10, 20, 30, 40
        };
        int[] shallowCopy = original;
        int[] deepCopy = Arrays.copyOf(original, original.length);
        shallowCopy[0] = 100;
        deepCopy[1] = 200;
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Shallow copy: " + Arrays.toString(shallowCopy));
        System.out.println("Deep copy: " + Arrays.toString(deepCopy));
    }
}
