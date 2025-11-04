import java.util.stream.IntStream;

public class Main {

    public boolean isPalindrome(String input) {

        if (input == null) {
            throw new NullPointerException("Zero is not allowed");
        }

        String cleaned = input.toLowerCase()
                .chars()
                .filter(Character::isLetterOrDigit)
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();

        int len = cleaned.length();


        return IntStream.range(0, len / 2)
                .allMatch(i -> cleaned.charAt(i) == cleaned.charAt(len - 1 - i));
    }


    public static void main(String[] args) {
        Main checker = new Main();
        String input = "abcdefghij";
        System.out.println(checker.isPalindrome(input));
        String input2 = "abba";
        System.out.println(checker.isPalindrome(input2));
        try {
            checker.isPalindrome(null);
        } catch (NullPointerException e) {
            System.out.println("null: " + e.getMessage());
        }
    }
}