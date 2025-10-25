import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string to test");
        String testString = scanner.next();
        if(isPalindrome(testString)){
            System.out.println("\"" + testString + "\" is a palindrome");
        }else {
            System.out.println("\"" + testString + "\" is not a palindrome");
        }
    }

    public static boolean isPalindrome(String input){
        // Normalize the string
        input = input.replaceAll("\\s+", "").toLowerCase();

        int length = input.length();

        // Loop to compare character from both ends
        for (int i = 0; i < length; i++) {
            if(input.charAt(i) != input.charAt(length - 1 -i)){
                return false; // Mismatch found
            }
        }
        // All match
        return true;
    }
}
