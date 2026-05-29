public class NumberPyramidPattern {
    public static void main(String[] args) {
        System.out.println("=== Number Pyramid Pattern ===\n");

        // Outer loop for rows
        for (int row = 1; row <= 5; row++) {
            // Inner loop for printing numbers in each row
            for (int num = 1; num <= row; num++) {
                System.out.print(num);
            }
            System.out.println(); // Move to next line after each row
        }
    }
}
