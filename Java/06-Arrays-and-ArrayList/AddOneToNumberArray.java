import java.util.ArrayList;

import java.util.Arrays;

public class AddOneToNumberArray {
    public static void main(String[] args) {
        int[] digits = {
            1, 2, 9, 9
        };
        ArrayList<Integer> reversed = new ArrayList<>();
        int carry = 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            int sum = digits[i] + carry;
            reversed.add(sum % 10);
            carry = sum / 10;
        }
        if (carry > 0) reversed.add(carry);
        int[] result = new int[reversed.size()];
        for (int i = 0; i < reversed.size(); i++) result[i] = reversed.get(reversed.size() - 1 - i);
        System.out.println(Arrays.toString(result));
    }
}
