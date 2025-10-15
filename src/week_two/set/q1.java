package week_two.set;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * 가장 많이 등장한 원소 (Top K Frequent Elements)
 * 배열에서 가장 많이 등장한 원소 k개를 구하라.
 *
 * HashMap으로 빈도를 세고, 우선순위 큐/정렬 결합.
 *
 * HashSet만으로 가능한가? (어떤 점에서 불가능할까?)
 */
public class q1 {
    private char[] test = {'k','j','k','j','k','k','k','k','k','k'};

    public int checkElementTop(char[] inputs){
        Map<Character, Integer> checkMap = new HashMap<>();
        for(char c: inputs){
            checkMap.compute(c, (k, getValues) -> getValues + 1);
        }
        return checkMap.entrySet().stream().max(Comparator.comparingInt(Map.Entry::getValue)).get().getValue();
    }
}
