public class PassingArrayToMethod {
    public static void change(int[] values) {
        values[2] = 99;
    }
    public static void main(String[] args) {
        int[] values = {
            10, 30, 40
        };
        System.out.println(values[2]);
        change(values);
        System.out.println(values[2]);
    }
}
