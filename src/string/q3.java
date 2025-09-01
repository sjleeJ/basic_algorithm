package string;

import java.util.Arrays;

/**
 팰린드롬 확인
 핵심 포인트:
 문자열 양 끝 비교 → 투 포인터
 공백/특수문자 처리 여부
 대소문자 통일 필요 여부
 */
public class q3 {
    public Boolean isCheck(String input){
        return input.equals(reserve(input));
    }

    public Boolean isCheck2(String input){
        char[] inputArray = input.toCharArray();
        int left = 0;
        int right = inputArray.length-1;
        while(left<right){
            if(inputArray[left] != inputArray[right]) return false;
            left++;
            right--;
        }
        return true;
    }
    public String reserve(String input){
        return new StringBuilder(input).reverse().toString();
    }
}
