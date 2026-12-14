public class TypeCasting {
    public static void main(String[] args) {
        char letter = 'a';
        int asciiValue = letter;
        System.out.println(asciiValue);
        int number = 39;
        char character = (char) number;
        System.out.println(character);
    }
}
