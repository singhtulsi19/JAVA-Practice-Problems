import java.util.Scanner; // Importing Scanner class to read user input from the console

public class lvl1problem1 {

    /**
     * Method to calculate Simple Interest
     * Formula: SI = (Principal * Rate * Time) / 100
     *
     * @param principal - The initial amount of money (loan or investment)
     * @param rate      - The annual interest rate (in percentage)
     * @param time      - The time period (in years)
     * @return          - The calculated simple interest value
     */
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        // Apply the Simple Interest formula and return the result
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {

        // Create a Scanner object to take input from the user via the keyboard
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the Principal amount
        System.out.print("Enter Principal: ");

        // Read and store the principal value entered by the user as a double
        double principal = scanner.nextDouble();

        // Prompt the user to enter the Rate of Interest
        System.out.print("Enter Rate of Interest: ");

        // Read and store the rate value entered by the user as a double
        double rate = scanner.nextDouble();

        // Prompt the user to enter the Time period
        System.out.print("Enter Time (in years): ");

        // Read and store the time value entered by the user as a double
        double time = scanner.nextDouble();

        // Call the calculateSimpleInterest() method by passing principal, rate, and time
        // Store the returned result in the simpleInterest variable
        double simpleInterest = calculateSimpleInterest(principal, rate, time);

        // Display the final result in the required output format
        // Concatenating all variables into the output message using the + operator
        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);

        // Close the scanner object to free up system resources and prevent memory leaks
        scanner.close();
    }
}