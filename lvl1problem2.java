import java.util.Scanner;

public class lvl1problem2 {

    public static String createSubstringUsingCharAt(String text, int startIndex, int endIndex) {
        StringBuilder substringBuilder = new StringBuilder();

        for (int index = startIndex; index < endIndex; index++) {
            substringBuilder.append(text.charAt(index));
        }

        return substringBuilder.toString();
    }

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

        System.out.print("Enter the text: ");
        String text = scanner.next();

        System.out.print("Enter the start index: ");
        int startIndex = scanner.nextInt();

        System.out.print("Enter the end index: ");
        int endIndex = scanner.nextInt();

        if (startIndex < 0 || endIndex > text.length() || startIndex > endIndex) {
            System.out.println("Invalid indexes. Use indexes between 0 and " + text.length() + ".");
            scanner.close();
            return;
        }

        String userDefinedSubstring = createSubstringUsingCharAt(text, startIndex, endIndex);
        String builtInSubstring = text.substring(startIndex, endIndex);
        boolean areSame = compareStringsUsingCharAt(userDefinedSubstring, builtInSubstring);

        System.out.println("Substring using charAt(): " + userDefinedSubstring);
        System.out.println("Substring using substring(): " + builtInSubstring);
        System.out.println("Both substrings are the same: " + areSame);

        scanner.close();
    }
}
