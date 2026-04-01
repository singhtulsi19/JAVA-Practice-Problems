import java.util.Scanner; // Importing Scanner class to read user input from the console

public class lvl2problem1 {

    /**
     * Method to find all factors of the given number and store them in an array
     * Uses TWO loops:
     *   Loop 1 => Counts how many factors exist (to determine array size)
     *   Loop 2 => Fills the array with the actual factor values
     *
     * @param number - The number whose factors are to be found
     * @return       - An integer array containing all factors of the number
     */
    public static int[] findFactors(int number) {

        // -------------------------------------------------------
        // LOOP 1: Count how many factors the number has
        // A factor of n is any number that divides n without leaving a remainder
        // -------------------------------------------------------
        int count = 0; // Initialize counter to track number of factors found

        for (int i = 1; i <= number; i++) { // Loop from 1 to the number itself
            if (number % i == 0) {          // Check if i divides the number exactly (no remainder)
                count++;                    // If yes, increment the factor count
            }
        }

        // Now that we know the total number of factors, we can create an array of exact size
        // This avoids wasting memory by not creating an oversized array
        int[] factorsArray = new int[count]; // Initialize array with the exact factor count

        // -------------------------------------------------------
        // LOOP 2: Store each factor into the array
        // -------------------------------------------------------
        int index = 0; // Index to track the current position while filling the array

        for (int i = 1; i <= number; i++) { // Loop from 1 to the number again
            if (number % i == 0) {          // Check if i is a factor (same condition as Loop 1)
                factorsArray[index] = i;    // Store the factor at the current index position
                index++;                    // Move to the next index for the next factor
            }
        }

        return factorsArray; // Return the fully filled factors array
    }

    /**
     * Method to calculate the SUM of all factors in the array
     * Iterates through each element and adds it to a running total
     *
     * @param factorsArray - Array containing all factors of the number
     * @return             - The sum of all factors
     */
    public static int findSum(int[] factorsArray) {

        int sum = 0; // Initialize sum to 0 before adding any factors

        // Loop through each factor in the array and add it to the sum
        for (int i = 0; i < factorsArray.length; i++) {
            sum += factorsArray[i]; // Add current factor to the running sum
        }

        return sum; // Return the total sum of all factors
    }

    /**
     * Method to calculate the PRODUCT of all factors in the array
     * Iterates through each element and multiplies it into a running product
     *
     * @param factorsArray - Array containing all factors of the number
     * @return             - The product of all factors
     */
    public static long findProduct(int[] factorsArray) {

        long product = 1; // Initialize product to 1 (multiplying by 0 would always give 0)

        // Loop through each factor in the array and multiply it into the product
        for (int i = 0; i < factorsArray.length; i++) {
            product *= factorsArray[i]; // Multiply current factor into the running product
        }

        return product; // Return the total product of all factors
    }

    /**
     * Method to calculate the SUM OF SQUARES of all factors in the array
     * Uses Math.pow(x, 2) to square each factor before adding to the total
     *
     * @param factorsArray - Array containing all factors of the number
     * @return             - The sum of squares of all factors
     */
    public static double findSumOfSquares(int[] factorsArray) {

        double sumOfSquares = 0; // Initialize to 0 before accumulating squared values

        // Loop through each factor in the array
        for (int i = 0; i < factorsArray.length; i++) {

            // Math.pow(factorsArray[i], 2) => squares the current factor (raises it to the power of 2)
            // Add the squared value to the running total
            sumOfSquares += Math.pow(factorsArray[i], 2);
        }

        return sumOfSquares; // Return the total sum of squared factors
    }

    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a number
        System.out.print("Enter a number to find its factors: ");

        // Read and store the integer entered by the user
        int number = scanner.nextInt();

        // Call findFactors() to get all factors stored in an array
        int[] factorsArray = findFactors(number);

        // Display the factors array by looping through and printing each element
        System.out.print("Factors of " + number + " are: ");
        for (int i = 0; i < factorsArray.length; i++) {

            // Print each factor separated by a space
            // If it's the last factor, don't print a trailing space
            if (i == factorsArray.length - 1) {
                System.out.print(factorsArray[i]); // Last factor — no comma after
            } else {
                System.out.print(factorsArray[i] + ", "); // Print factor followed by comma
            }
        }
        System.out.println(); // Move to the next line after printing all factors

        // Call findSum() and display the result
        int sum = findSum(factorsArray);
        System.out.println("Sum of factors: " + sum);

        // Call findSumOfSquares() and display the result
        // Cast to int since factor values are whole numbers — result will always be a whole number
        double sumOfSquares = findSumOfSquares(factorsArray);
        System.out.println("Sum of squares of factors: " + (int) sumOfSquares);

        // Call findProduct() and display the result
        long product = findProduct(factorsArray);
        System.out.println("Product of factors: " + product);

        // Close the Scanner to release system resources
        scanner.close();
    }
}