package week_one.array;

import java.util.Arrays;

/**
 * 배열의 합/평균 구하기
 * 핵심 포인트:
 * 반복문 누적합
 * overflow 주의 (int 범위 넘어갈 수 있음 → long 고려)
 * 평균 구할 때 정수 나눗셈 vs 실수 나눗셈 차이
 */
public class q2 {
    public Long sum(long[] input){
        long value = 0L;
        for(long i: input){
            value = value+i;
        }
        return value;
    }
    public Long sum1(long[] input){
        return Arrays.stream(input).sum();
    }

    public Long avg(long[] input){
        int length = input.length;
        long sum = Arrays.stream(input).sum();
        return (long) Math.round(sum/length);
    }

    public Long avg2(long[] input){
        return Math.round(Arrays.stream(input).average().orElseThrow());
    }
}
