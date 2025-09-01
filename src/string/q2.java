package string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 문자 개수 세기
 * 핵심 포인트:
 * HashMap<Character,Integer> 활용
 * 아스키 범위 제한 시 int[256] or int[26] 배열로 최적화
 * 대소문자 구분 여부 고려
 */
public class q2 {
    public Map<Character, Integer> countChar(String input){
        Map<Character, Integer> countMap = new HashMap<>();
        for(char c : input.toCharArray()){
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }
        return countMap;
    }
}
