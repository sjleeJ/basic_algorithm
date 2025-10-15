package week_one.string;

import java.util.Arrays;

/**
 * 문자열 뒤집기
 * 핵심 포인트:
 * StringBuilder(str).reverse()
 * 직접 char 배열로 변환 후 swap
 * 불변성(immutable)인 String vs 가변 객체(StringBuilder)
 */
public class q1 {

    public String reserve(String input){
        char[] inputArray = input.toCharArray();
        int left = 0;
        int right = inputArray.length -1;
        while(left<right){
            char temp = inputArray[left];
            inputArray[left] = inputArray[right];
            inputArray[right] = temp;
            left++;
            right--;
        }
        return Arrays.toString(inputArray);
    }

    public String reserve1(String input){
        return new StringBuilder(input).reverse().toString();
    }
}
