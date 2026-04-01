import java.util.Scanner; // Importing Scanner class to enable reading input from the user

public class lvl1problem2 {

    /**
     * Method to calculate the maximum number of handshakes possible
     * Uses the combination formula: C(n, 2) = n * (n - 1) / 2
     * This formula gives the number of unique pairs that can be formed from n people
     * Each unique pair = one handshake
     *
     * @param numberOfStudents - Total number of students in the group
     * @return                 - Maximum number of possible handshakes
     */
    public static int calculateHandshakes(int numberOfStudents) {

        // Apply the combination formula: n * (n - 1) / 2
        // n     => total number of students
        // n - 1 => each student shakes hands with every OTHER student (not themselves)
        // / 2   => each handshake is shared between 2 people, so we avoid counting it twice
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {

        // Create a Scanner object to capture input from the console/keyboard
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the total number of students
        System.out.print("Enter the number of students: ");

        // Read and store the integer value entered by the user
        int numberOfStudents = scanner.nextInt();

        // Call the calculateHandshakes() method with the number of students
        // Store the returned result (maximum handshakes) in the handshakes variable
        int handshakes = calculateHandshakes(numberOfStudents);

        // Display the result showing how many unique handshakes are possible
        System.out.println("The maximum number of possible handshakes among " +
                numberOfStudents + " students is: " + handshakes);

        // Close the scanner to release resources once input reading is done
        scanner.close();
    }
}