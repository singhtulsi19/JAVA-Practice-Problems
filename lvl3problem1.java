import java.util.Scanner;

public class lvl3problem1 {

    public static final int TEAM_SIZE = 10;

    public static String[] findBMIAndStatus(double weightInKilograms, double heightInCentimeters) {
        double heightInMeters = heightInCentimeters / 100.0;
        double bmi = weightInKilograms / (heightInMeters * heightInMeters);
        String status;

        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25.0) {
            status = "Normal";
        } else if (bmi < 40.0) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[] {
            String.format("%.2f", heightInCentimeters),
            String.format("%.2f", weightInKilograms),
            String.format("%.2f", bmi),
            status
        };
    }

    public static String[][] buildBMIReport(double[][] heightWeightData) {
        String[][] bmiReport = new String[heightWeightData.length][4];

        for (int person = 0; person < heightWeightData.length; person++) {
            double weightInKilograms = heightWeightData[person][0];
            double heightInCentimeters = heightWeightData[person][1];
            bmiReport[person] = findBMIAndStatus(weightInKilograms, heightInCentimeters);
        }

        return bmiReport;
    }

    public static void displayBMIReport(String[][] bmiReport) {
        System.out.printf("%-8s %-12s %-12s %-10s %-15s%n", "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");

        for (int person = 0; person < bmiReport.length; person++) {
            System.out.printf(
                "%-8d %-12s %-12s %-10s %-15s%n",
                person + 1,
                bmiReport[person][0],
                bmiReport[person][1],
                bmiReport[person][2],
                bmiReport[person][3]
            );
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] heightWeightData = new double[TEAM_SIZE][2];

        for (int person = 0; person < TEAM_SIZE; person++) {
            System.out.println("Enter details for person " + (person + 1) + ":");

            System.out.print("Enter weight in kilograms: ");
            heightWeightData[person][0] = scanner.nextDouble();

            System.out.print("Enter height in centimeters: ");
            heightWeightData[person][1] = scanner.nextDouble();
        }

        String[][] bmiReport = buildBMIReport(heightWeightData);

        System.out.println();
        displayBMIReport(bmiReport);

        scanner.close();
    }
}
