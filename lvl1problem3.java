import java.util.Arrays;
import java.util.Scanner;

public class lvl1problem3 {

    public static char[] getCharactersWithoutToCharArray(String text) {
        char[] characters = new char[text.length()];

        for (int index = 0; index < text.length(); index++) {
            characters[index] = text.charAt(index);
        }

        return characters;
    }

    public static boolean compareCharacterArrays(char[] firstArray, char[] secondArray) {
        if (firstArray.length != secondArray.length) {
            return false;
        }

        for (int index = 0; index < firstArray.length; index++) {
            if (firstArray[index] != secondArray[index]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = scanner.next();

        char[] userDefinedCharacters = getCharactersWithoutToCharArray(text);
        char[] builtInCharacters = text.toCharArray();
        boolean areSame = compareCharacterArrays(userDefinedCharacters, builtInCharacters);

        System.out.println("Characters using user-defined method: " + Arrays.toString(userDefinedCharacters));
        System.out.println("Characters using toCharArray(): " + Arrays.toString(builtInCharacters));
        System.out.println("Both character arrays are the same: " + areSame);

        scanner.close();
    }
}
