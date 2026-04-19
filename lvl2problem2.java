import java.util.Arrays;
import java.util.Scanner;

public class lvl2problem2 {

    public static int findLengthWithoutLength(String text) {
        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException exception) {
            return count;
        }
    }

    public static int countWords(String text) {
        int length = findLengthWithoutLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        for (int index = 0; index < length; index++) {
            if (text.charAt(index) != ' ') {
                if (!insideWord) {
                    wordCount++;
                    insideWord = true;
                }
            } else {
                insideWord = false;
            }
        }

        return wordCount;
    }

    public static String createSubstringUsingCharAt(String text, int startIndex, int endIndex) {
        StringBuilder substringBuilder = new StringBuilder();

        for (int index = startIndex; index < endIndex; index++) {
            substringBuilder.append(text.charAt(index));
        }

        return substringBuilder.toString();
    }

    public static String[] splitTextIntoWords(String text) {
        int length = findLengthWithoutLength(text);
        int wordCount = countWords(text);

        if (wordCount == 0) {
            return new String[0];
        }

        int[] wordEndIndexes = new int[wordCount];
        int boundaryIndex = 0;

        for (int index = 0; index < length; index++) {
            if (text.charAt(index) != ' ' && (index == length - 1 || text.charAt(index + 1) == ' ')) {
                wordEndIndexes[boundaryIndex] = index + 1;
                boundaryIndex++;
            }
        }

        String[] words = new String[wordCount];
        int wordStart = 0;

        while (wordStart < length && text.charAt(wordStart) == ' ') {
            wordStart++;
        }

        for (int index = 0; index < wordCount; index++) {
            words[index] = createSubstringUsingCharAt(text, wordStart, wordEndIndexes[index]);
            wordStart = wordEndIndexes[index];

            while (wordStart < length && text.charAt(wordStart) == ' ') {
                wordStart++;
            }
        }

        return words;
    }

    public static boolean compareStringArrays(String[] firstArray, String[] secondArray) {
        if (firstArray.length != secondArray.length) {
            return false;
        }

        for (int index = 0; index < firstArray.length; index++) {
            if (!firstArray[index].equals(secondArray[index])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        String[] userDefinedWords = splitTextIntoWords(text);
        String[] builtInWords;

        if (text.trim().isEmpty()) {
            builtInWords = new String[0];
        } else {
            builtInWords = text.trim().split(" +");
        }

        boolean areSame = compareStringArrays(userDefinedWords, builtInWords);

        System.out.println("Words using user-defined method: " + Arrays.toString(userDefinedWords));
        System.out.println("Words using split(): " + Arrays.toString(builtInWords));
        System.out.println("Both arrays are the same: " + areSame);

        scanner.close();
    }
}
