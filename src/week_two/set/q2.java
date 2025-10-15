package week_two.set;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * 교집합 찾기 (Intersection of Two Arrays)
 * 두 배열이 주어졌을 때, 교집합을 반환하라.
 * HashSet을 쓰면 좋은 경우.
 * HashMap을 쓰면 어떤 추가적인 정보를 얻을 수 있을까? (예: 빈도 고려)
 */
public class q2 {
    int[] array1 = {1,2,3,4,5,6,7};
    int[] array2 = {2,5,7,8,9,0};
    int[] result = {2,5,7};

    public List<Integer> hashSetCheck(int[] array1, int[] array2) {
        HashSet<Integer> data = new HashSet<>();
        List<Integer> resultData = new ArrayList<>();
        for(Integer a: array1) {
            data.add(a);
        }
        for(Integer b: array2){
            if(data.contains(b)) resultData.add(b);

        }
        return resultData;
    }
}
