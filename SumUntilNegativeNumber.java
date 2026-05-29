import java.util.Scanner;

public class SumUntilNegativeNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sum Until Negative Number ===");
        System.out.println("Enter numbers (negative number to stop):\n");

        int sum = 0;
        int count = 0;

        // Keep taking numbers until negative number is entered
        while (true) {
            System.out.print("Enter number: ");
            int number = scanner.nextInt();

            // Check if number is negative
            if (number < 0) {
                System.out.println();
                System.out.println("Negative number entered: " + number);
                System.out.println("Stopping...");
                break; // Exit loop when negative number is entered
            }

            // Add to sum
            sum += number;
            count++;
            System.out.println("Current sum: " + sum);
        }

        // Display final sum
        System.out.println();
        System.out.println("=== Results ===");
        System.out.println("Total numbers entered: " + count);
        System.out.println("Final Sum: " + sum);

        scanner.close();
    }
}
