// Class to convert kilometers to miles
class JAVAPracticeProblem3 {

    public static void main(String[] args) {

        // Create variable for distance in kilometers
        double kilometers = 10.8;

        // Create conversion factor
        double conversionFactor = 1.6;

        // Compute miles
        double miles = kilometers / conversionFactor;

        // Display result
        System.out.println("The distance " + kilometers + 
                           " km in miles is " + miles);
    }
}
