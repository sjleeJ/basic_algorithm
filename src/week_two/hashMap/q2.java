package week_two.hashMap;

import java.util.HashMap;

/**
 * 정수 배열에서 중복된 값이 있는지 확인하라.
 */
public class q2 {
    private int[] duplicateArray = {1,2,3,4,5,1,6};
    private int[] notDuplicateArray = {1,2,3,4,5,6,7};
    private HashMap<Integer, Integer> values = new HashMap<Integer, Integer>();

    public void checkDuplicateByMap(int[] input) {
        HashMap<Integer, Integer> values = new HashMap<>(); // 지역 변수로 선언하는 게 안전

        for (int i : input) {
            Integer value = values.get(i);
            if (value == null) {
                values.put(i, 1);
            } else {
                System.out.println("중복 값 있음: " + i);
                return; // 중복 발견 즉시 종료
            }
        }
        System.out.println("중복 없음");
    }

}
