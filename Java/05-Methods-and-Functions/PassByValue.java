public class PassByValue {
    public static void change(int value) {
        value = 10;
    }
    public static void main(String[] args) {
        int value = 6;
        System.out.println(value);
        change(value);
        System.out.println(value);
    }
}
