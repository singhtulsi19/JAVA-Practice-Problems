import java.util.Scanner;

// Class to convert Celsius to Fahrenheit
class JAVApracticeproblemslevel3_1 {

    public static void main(String[] args) {

        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Create variable for temperature in Celsius
        double celsius;

        // Take user input
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        // Convert Celsius to Fahrenheit
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // Display result
        System.out.println("The " + celsius + 
                           " celsius is " + 
                           fahrenheitResult + 
                           " fahrenheit");

        // Close Scanner
        input.close();
    }
}
