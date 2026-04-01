import java.util.Scanner; // Importing Scanner class to read the user input from the console

public class lvl2problem2 {

    /**
     * Recursive Method to find the sum of first N natural numbers
     *
     * How recursion works here:
     *   sumRecursive(5) => 5 + sumRecursive(4)
     *   sumRecursive(4) => 4 + sumRecursive(3)
     *   sumRecursive(3) => 3 + sumRecursive(2)
     *   sumRecursive(2) => 2 + sumRecursive(1)
     *   sumRecursive(1) => 1  (BASE CASE — recursion stops here)
     *
     *   Then it unwinds back:
     *   1 => 2+1=3 => 3+3=6 => 4+6=10 => 5+10=15 ✓
     *
     * @param n - The natural number up to which the sum is calculated
     * @return  - The sum of all natural numbers from 1 to n
     */
    public static int sumRecursive(int n) {

        // BASE CASE: When n reaches 1, stop the recursion and return 1
        // Without a base case, recursion would go on forever (infinite loop)
        if (n == 1) {
            return 1; // The sum of first 1 natural number is simply 1
        }

        // RECURSIVE CASE: Add n to the result of sumRecursive(n - 1)
        // Each call reduces the problem by 1 until it reaches the base case
        return n + sumRecursive(n - 1);
    }

    /**
     * Method to calculate the sum of first N natural numbers using the formula
     * Formula: sum = n * (n + 1) / 2
     *
     * This is a direct mathematical formula (Gauss's formula)
     * It computes the result in a single step — no loops or recursion needed
     * Example: n=5 => 5 * (5+1) / 2 => 5 * 6 / 2 => 30 / 2 => 15 ✓
     *
     * @param n - The natural number up to which the sum is calculated
     * @return  - The sum calculated using the formula
     */
    public static int sumUsingFormula(int n) {

        // Apply Gauss's formula directly and return the computed result
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {

        // Create a Scanner object to capture input from the user via the console
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number (must be a Natural Number i.e greater than 0): ");

        // Read and store the number entered by the user
        int n = scanner.nextInt();

        // -------------------------------------------------------
        // VALIDATION: Check whether the entered number is a Natural Number
        // Natural numbers are positive integers: 1, 2, 3, 4, 5, ...
        // Zero and negative numbers are NOT natural numbers
        // -------------------------------------------------------
        if (n <= 0) {
            // If the input is 0 or negative, display an error and stop the program
            System.out.println("Invalid input! Please enter a Natural Number (greater than 0).");
        } else {
            // Input is valid — proceed with both computation methods

            // -------------------------------------------------------
            // METHOD 1: Calculate sum using Recursion
            // -------------------------------------------------------
            int recursiveResult = sumRecursive(n);

            // Display the result obtained from the recursive method
            System.out.println("\nSum of first " + n + " natural numbers using Recursion : " + recursiveResult);

            // -------------------------------------------------------
            // METHOD 2: Calculate sum using the Formula n*(n+1)/2
            // -------------------------------------------------------
            int formulaResult = sumUsingFormula(n);

            // Display the result obtained from the formula method
            System.out.println("Sum of first " + n + " natural numbers using Formula  : " + formulaResult);

            // -------------------------------------------------------
            // COMPARISON: Verify both methods give the same result
            // -------------------------------------------------------
            if (recursiveResult == formulaResult) {
                // Both results match — the recursive method is verified as correct
                System.out.println("\nBoth results match! ✓");
                System.out.println("Recursive Method and Formula both correctly give: " + recursiveResult);
            } else {
                // This block should never execute for valid inputs
                // Included for completeness and safe error handling
                System.out.println("\nResults do NOT match. Something went wrong!");
            }
        }

        // Close the Scanner object to free up system resources
        scanner.close();
    }
}
