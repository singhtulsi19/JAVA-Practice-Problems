import java.util.Scanner;

public class Lvl1prblm2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int number3 = sc.nextInt();

        boolean result = (number1 < number2 && number1 < number3);

        System.out.println("Is the first number the smallest? " + result);

        sc.close();
    }
}