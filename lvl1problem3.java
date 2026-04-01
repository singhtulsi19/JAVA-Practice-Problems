import java.util.Scanner; // Importing Scanner class to read the triangle side values from the user
import java.lang.Math;    // Importing Math class to use Math.ceil() for rounding up the number of rounds

public class lvl1problem3 {

    /**
     * Method to calculate the number of rounds needed to complete a 5 km run
     * Steps:
     *  1. Calculate the perimeter of the triangle (sum of all 3 sides)
     *  2. Convert 5 km to meters (5 * 1000 = 5000 meters)
     *  3. Divide total distance by perimeter to get number of rounds
     *  4. Use Math.ceil() to round UP — because a partial round still requires
     *     completing a full round to cross the 5 km mark
     *
     * @param side1 - Length of the first side of the triangle (in meters)
     * @param side2 - Length of the second side of the triangle (in meters)
     * @param side3 - Length of the third side of the triangle (in meters)
     * @return      - Minimum number of complete rounds needed to cover 5 km
     */
    public static double calculateRounds(double side1, double side2, double side3) {

        // Calculate the perimeter of the triangle
        // Perimeter = sum of all three sides (all values are in meters)
        double perimeterInMeters = side1 + side2 + side3;

        // Convert the target distance from kilometers to meters
        // 1 km = 1000 meters, so 5 km = 5000 meters
        double totalDistanceInMeters = 5 * 1000;

        // Divide total distance by perimeter to get the number of rounds
        // Math.ceil() rounds UP to the nearest whole number
        // Example: 16.67 rounds => 17 rounds (athlete can't do a partial round)
        return Math.ceil(totalDistanceInMeters / perimeterInMeters);
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept user input from the console
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the length of the first side of the triangle
        System.out.print("Enter Side 1 of the triangle (in meters): ");

        // Read and store the first side value as a double
        double side1 = scanner.nextDouble();

        // Prompt the user to enter the length of the second side of the triangle
        System.out.print("Enter Side 2 of the triangle (in meters): ");

        // Read and store the second side value as a double
        double side2 = scanner.nextDouble();

        // Prompt the user to enter the length of the third side of the triangle
        System.out.print("Enter Side 3 of the triangle (in meters): ");

        // Read and store the third side value as a double
        double side3 = scanner.nextDouble();

        // Call the calculateRounds() method by passing all three sides
        // The method returns the number of rounds needed as a double (due to Math.ceil)
        double rounds = calculateRounds(side1, side2, side3);

        // Calculate perimeter again here just to display it in the output
        // This gives the user context about how the result was calculated
        double perimeter = side1 + side2 + side3;

        // Display the perimeter of the triangular park
        System.out.println("Perimeter of the triangular park: " + perimeter + " meters");

        // Display the number of rounds needed
        // Cast rounds to int since Math.ceil() always returns a whole number as a double
        // Example: Math.ceil(16.67) = 17.0 → (int) 17.0 = 17
        System.out.println("The athlete must complete " + (int) rounds +
                " rounds to finish a 5 km run.");

        // Close the scanner object once all inputs have been read to free up memory
        scanner.close();
    }
}