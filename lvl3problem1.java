import java.util.Random; // Importing Random class to generate random height values for each player

public class lvl3problem1 {

    /**
     * Method to calculate the SUM of all heights in the array
     * Iterates through each element and adds it to a running total
     *
     * @param heights - Array containing the heights of all 11 players
     * @return        - The total sum of all player heights
     */
    public static int findSum(int[] heights) {

        int sum = 0; // Initialize sum to 0 before adding any heights

        // Loop through each element in the heights array
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i]; // Add the current player's height to the running sum
        }

        return sum; // Return the total sum of all heights
    }

    /**
     * Method to calculate the MEAN (average) height of all players
     * Formula: Mean = Sum of all heights / Number of players
     *
     * @param heights - Array containing the heights of all 11 players
     * @return        - The mean (average) height as a double for decimal precision
     */
    public static double findMeanHeight(int[] heights) {

        // Call the findSum() method to get the total sum of all heights
        // Avoids rewriting the sum logic and promotes code reuse
        int sum = findSum(heights);

        // Divide the total sum by the number of players (array length)
        // Cast sum to double to ensure decimal division (not integer division)
        // Example: 11 players, total sum = 2035 => mean = 2035.0 / 11 = 185.0
        double mean = (double) sum / heights.length;

        return mean; // Return the calculated mean height
    }

    /**
     * Method to find the SHORTEST height among all players
     * Assumes the first element is the shortest, then compares with the rest
     *
     * @param heights - Array containing the heights of all 11 players
     * @return        - The minimum (shortest) height found in the array
     */
    public static int findShortestHeight(int[] heights) {

        // Assume the first player's height is the shortest to start comparison
        int shortest = heights[0];

        // Loop through the remaining elements starting from index 1
        // (No need to compare index 0 with itself)
        for (int i = 1; i < heights.length; i++) {

            // If the current player's height is less than the current shortest
            if (heights[i] < shortest) {
                shortest = heights[i]; // Update shortest with the new smaller value
            }
        }

        return shortest; // Return the smallest height found
    }

    /**
     * Method to find the TALLEST height among all players
     * Assumes the first element is the tallest, then compares with the rest
     *
     * @param heights - Array containing the heights of all 11 players
     * @return        - The maximum (tallest) height found in the array
     */
    public static int findTallestHeight(int[] heights) {

        // Assume the first player's height is the tallest to start comparison
        int tallest = heights[0];

        // Loop through the remaining elements starting from index 1
        // (No need to compare index 0 with itself)
        for (int i = 1; i < heights.length; i++) {

            // If the current player's height is greater than the current tallest
            if (heights[i] > tallest) {
                tallest = heights[i]; // Update tallest with the new larger value
            }
        }

        return tallest; // Return the largest height found
    }

    public static void main(String[] args) {

        // Create an integer array named heights with size 11
        // A standard football team has exactly 11 players on the field
        int[] heights = new int[11];

        // Create a Random object to generate random height values for each player
        Random random = new Random();

        // -------------------------------------------------------
        // Fill the heights array with random values in range 150 to 250 cms
        // Formula to generate a random number in a range:
        //   random.nextInt(max - min + 1) + min
        //   => random.nextInt(250 - 150 + 1) + 150
        //   => random.nextInt(101) + 150
        //   => Gives a value between 150 and 250 (inclusive)
        // -------------------------------------------------------
        for (int i = 0; i < heights.length; i++) {
            heights[i] = random.nextInt(101) + 150; // Random height between 150 and 250 cms
        }

        // -------------------------------------------------------
        // Display the generated heights for all 11 players
        // -------------------------------------------------------
        System.out.println("===== Football Team - Player Heights =====");
        System.out.println();

        // Loop through the heights array and print each player's height
        for (int i = 0; i < heights.length; i++) {
            // i + 1 used so player numbering starts from 1 instead of 0
            System.out.println("Player " + (i + 1) + " Height: " + heights[i] + " cms");
        }

        System.out.println();
        System.out.println("==========================================");

        // -------------------------------------------------------
        // Call findSum() to get the total sum of all player heights
        // -------------------------------------------------------
        int sum = findSum(heights);

        // Display the total sum of all heights
        System.out.println("Total Sum of Heights     : " + sum + " cms");

        // -------------------------------------------------------
        // Call findMeanHeight() to calculate and get the average height
        // -------------------------------------------------------
        double meanHeight = findMeanHeight(heights);

        // Display the mean height rounded to 2 decimal places using printf
        // "%.2f" formats the double to exactly 2 decimal places
        System.out.printf("Mean Height of Players   : %.2f cms%n", meanHeight);

        // -------------------------------------------------------
        // Call findShortestHeight() to find the minimum height
        // -------------------------------------------------------
        int shortestHeight = findShortestHeight(heights);

        // Display the shortest (minimum) height
        System.out.println("Shortest Player Height   : " + shortestHeight + " cms");

        // -------------------------------------------------------
        // Call findTallestHeight() to find the maximum height
        // -------------------------------------------------------
        int tallestHeight = findTallestHeight(heights);

        // Display the tallest (maximum) height
        System.out.println("Tallest Player Height    : " + tallestHeight + " cms");

        System.out.println("==========================================");
    }
}
