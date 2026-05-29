import java.util.Scanner;

public class PalindromeNumberChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Palindrome Number Checker ===");
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int originalNumber = number;
        int reversedNumber = 0;

        // Reverse the number
        while (number > 0) {
            int digit = number % 10; // Get last digit
            reversedNumber = reversedNumber * 10 + digit; // Add digit to reversed number
            number = number / 10; // Remove last digit from original
        }

        // Compare reversed number with original number
        System.out.println();
        System.out.println("Original number: " + originalNumber);
        System.out.println("Reversed number: " + reversedNumber);
        System.out.println();

        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " → Palindrome");
        } else {
            System.out.println(originalNumber + " → Not Palindrome");
        }

        scanner.close();
    }
}
