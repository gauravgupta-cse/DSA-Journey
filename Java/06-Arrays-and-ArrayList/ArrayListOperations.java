import java.util.ArrayList;

public class ArrayListOperations {
    public static void main(String[] args) {
        ArrayList<Integer> values = new ArrayList<>();
        values.add(25);
        values.add(15);
        System.out.println(values.get(1));
        values.set(0, 50);
        values.add(53);
        values.add(1, 100);
        values.remove(values.size() - 1);
        int left = 0, right = values.size() - 1;
        while (left < right) {
            int temp = values.get(left);
            values.set(left, values.get(right));
            values.set(right, temp);
            left++;
            right--;
        }
        System.out.println(values);
    }
}
