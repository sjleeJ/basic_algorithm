package string;

import java.util.Arrays;

/**
 * 대소문자 변환
 */
public class q4 {
    public String changeAlphabet(String input) {
        char[] inputArray = input.toCharArray();
        char[] outputArray = new char[inputArray.length];

        for (int j = 0; j < inputArray.length; j++) {
            char c = inputArray[j];
            if (Character.isUpperCase(c)) {
                outputArray[j] = Character.toLowerCase(c);
            } else {
                outputArray[j] = Character.toUpperCase(c);
            }
        }
        return new String(outputArray);
    }
}
