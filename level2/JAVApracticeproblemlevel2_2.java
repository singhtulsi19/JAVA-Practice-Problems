import java.util.Scanner;

// Class to compute area of triangle
class JAVApracticeproblemlevel2_2 {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Create variables for base and height
        double base;
        double height;

        // Take user inputs
        System.out.print("Enter base in cm: ");
        base = input.nextDouble();

        System.out.print("Enter height in cm: ");
        height = input.nextDouble();

        // Compute area in square centimeters
        double areaInSqCm = 0.5 * base * height;

        // Conversion factor (1 inch = 2.54 cm)
        double conversionFactor = 2.54;

        // Convert sq cm to sq inches
        double areaInSqIn = areaInSqCm / (conversionFactor * conversionFactor);

        // Display results
        System.out.println("The Area of the triangle in sq in is "
                + areaInSqIn + " and sq cm is " + areaInSqCm);

        input.close();
    }
}
