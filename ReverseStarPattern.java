public class ReverseStarPattern {
    public static void main(String[] args) {
        System.out.println("=== Reverse Star Pattern ===\n");

        // Outer loop for rows (5 down to 1)
        for (int row = 5; row >= 1; row--) {
            // Inner loop for printing stars in each row
            for (int star = 1; star <= row; star++) {
                System.out.print("*");
            }
            System.out.println(); // Move to next line after each row
        }
    }
}
