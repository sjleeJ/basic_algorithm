package week_two.hashMap;

import java.util.Arrays;
import java.util.HashMap;

/**
 * 문자열 배열에서 각 문자열이 몇 번 등장했는지 카운트하라.
 * 예: ["apple","banana","apple"] → {"apple":2, "banana":1}
 */
public class q1 {
    private String[] fruits = {"apple","banana","apple"};
    private HashMap<String, Integer> myHashMap = new HashMap<String, Integer>();

    public void check(String[] inputs) {
        for(String s:inputs) {
            Integer count = myHashMap.get(s);
            if(count!=null) {
                myHashMap.put(s, count+1);
            } else myHashMap.put(s,1);
        }
    }
}
