import java.util.Scanner;

public class lvl2prblm1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            for (int i = 1; i <= number; i++) {

                if (i % 2 == 0) {
                    System.out.println(i + " is an Even number");
                } else {
                    System.out.println(i + " is an Odd number");
                }

            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        sc.close();
    }
}