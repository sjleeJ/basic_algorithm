package array;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * 배열 뒤집기 (reverse)
 * 핵심 포인트:
 * 투 포인터 사용 (left, right)
 * swap 과정 이해
 * Collections.reverse(Arrays.asList()) 같은 라이브러리도 가능하나 원리 이해 필요
 */
public class q3 {
    public int[] reverse(int[] input){
        int left = 0;
        int right = input.length -1;
        while(left<right){
            int temp = input[left];
            input[left] = input[right];
            input[right] = temp;
            left++;
            right--;
        }
        return input;
    }

    public int[] reverse1(int[] input){
        // int[] → Integer[]
        Integer[] boxed = Arrays.stream(input).boxed().toArray(Integer[]::new);

        List<Integer> list = Arrays.asList(boxed);
        Collections.reverse(list);

        // 다시 int[]로 변환
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
