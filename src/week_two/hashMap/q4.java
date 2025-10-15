package week_two.hashMap;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

//학생 이름과 점수가 주어졌을 때 최고 점수를 가진 학생을 찾아라.
public class q4 {

    public String check(){
        HashMap<String, Integer> value = new HashMap<>();
        value.put("kim",12);
        value.put("adam",14);
        value.put("agia",18);
        value.put("agel",21);
        Set<Map.Entry<String, Integer>> entries = value.entrySet();
        return entries.stream()
                .max(Comparator.comparingInt(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElse(null);

    }
}
