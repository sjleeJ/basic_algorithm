package string;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * 부분 문자열 찾기 – 문자열 내 특정 패턴 존재 여부 확인
 */
public class q5 {
    public Boolean findString(String input, String keyword){
        char[] inputArray = input.toCharArray();
        for(int i=0;i<input.length();i++){
            char[] keywords = Arrays.copyOfRange(inputArray, i, keyword.length());
            String keywordTest = new String(keywords);
            if(keywordTest.equals(keyword)) return true;
        }
        return false;
    }
}
