import java.util.Scanner;

public class lvl1problem1 {

    public static boolean compareStringsUsingCharAt(String firstText, String secondText) {
        if (firstText.length() != secondText.length()) {
            return false;
        }

        for (int index = 0; index < firstText.length(); index++) {
            if (firstText.charAt(index) != secondText.charAt(index)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String firstText = scanner.next();

        System.out.print("Enter the second string: ");
        String secondText = scanner.next();

        boolean userDefinedResult = compareStringsUsingCharAt(firstText, secondText);
        boolean builtInResult = firstText.equals(secondText);

        System.out.println("Result using charAt(): " + userDefinedResult);
        System.out.println("Result using equals(): " + builtInResult);
        System.out.println("Both results are the same: " + (userDefinedResult == builtInResult));

        scanner.close();
    }
}
