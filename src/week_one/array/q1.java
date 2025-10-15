package week_one.array;

import java.util.Arrays;

/**
 * 배열의 최대/최소값 찾기
 * 핵심 포인트:
 * 단순 선형 탐색 → O(n)
 * int min = Integer.MAX_VALUE; int max = Integer.MIN_VALUE;
 * 입력이 음수일 수도 있음을 고려
 */
public class q1 {
    //input[-1,5,7,2,8]
    public int findMaxValue(int[] input){
        int value = 0;
        for(int i: input){
            if(value<i) value = i;
        }
        return value;
    }
    public int findMaxValue2(int[] input){
        return Arrays.stream(input).max().orElseThrow();
    }

    public int findMinValue1(int[] input){
        int value = 0;
        for(int i: input){
            if(value>i) value = i;
        }
        return value;
    }

    public int findMinValue2(int[] input){
        return Arrays.stream(input).min().orElseThrow();
    }
}
