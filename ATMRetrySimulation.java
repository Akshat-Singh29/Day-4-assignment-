import java.util.Scanner;

public class ATMRetrySimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String correctPIN = "1234";
        String enteredPIN;
        int attempts = 0;

        System.out.println("=== ATM PIN Verification ===\n");

        // Keep asking for PIN until correct PIN is entered
        while (true) {
            System.out.print("Enter your PIN: ");
            enteredPIN = scanner.nextLine();
            attempts++;

            if (enteredPIN.equals(correctPIN)) {
                System.out.println();
                System.out.println("✓ PIN is Correct!");
                System.out.println("Access Granted!");
                System.out.println("Total attempts: " + attempts);
                break; // Exit loop when correct PIN is entered
            } else {
                System.out.println("✗ Incorrect PIN. Try again.");
                System.out.println("Attempts made: " + attempts + "\n");
            }
        }

        scanner.close();
    }
}
