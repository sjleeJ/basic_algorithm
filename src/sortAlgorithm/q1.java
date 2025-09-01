package sortAlgorithm;

import java.lang.reflect.Array;
import java.util.*;

/**
 * 1. 숫자 정렬하기
 * 문제: N개의 숫자가 주어졌을 때, 이를 오름차순으로 정렬하시오.
 * 입력: [5, 1, 4, 2, 3]
 * 출력: [1, 2, 3, 4, 5]
 * 🔁 연습: 선택정렬, 삽입정렬, 병합정렬 등으로 직접 구현
 */
public class q1 {

    public int[] bubbleSort(int[] input){
        int[] outPut = input.clone();

        for(int i=0;i<outPut.length-1;i++){
            for (int j = 0; j < outPut.length - 1 - i; j++) {
                if (outPut[j] > outPut[j + 1]) {
                    int temp = outPut[j];
                    outPut[j] = outPut[j + 1];
                    outPut[j + 1] = temp;
                }
            }

        }
        return outPut;
    }

    public int[] selectionSort(int[] input){
        int[] outPutData = input.clone();

        for(int i=0;i < outPutData.length-1;i++){
            int minIndex = i;
            for(int j = i+1;j<outPutData.length;j++){
                if (outPutData[j] < outPutData[minIndex]) {
                    minIndex = j;
                }
            }
            // swap
            if (minIndex != i) {
                int temp = outPutData[i];
                outPutData[i] = outPutData[minIndex];
                outPutData[minIndex] = temp;
            }
        }
        return outPutData;
    }

    public int[] insertionSort(int[] input) {
        int[] arr = input.clone(); // 원본 보호를 위해 복사

        for (int i = 1; i < arr.length; i++) {   // (1) i가 삽입 대상 key 위치를 지정
            int key = arr[i];                    // (2) 현재 삽입할 값 key 저장
            int j = i - 1;                      // (3) key 왼쪽에 이미 정렬된 부분의 마지막 인덱스
            while (j >= 0 && arr[j] > key) {   // (4) 정렬된 부분에서 key보다 큰 값들만 오른쪽으로 이동
                arr[j + 1] = arr[j];            // (5) 큰 값을 오른쪽으로 밀기
                j--;                           // (6) 왼쪽으로 이동하면서 비교 계속
            }
            arr[j + 1] = key;                  // (7) key를 정확한 위치에 삽입
        }
        return arr;
    }


    public int[] mergeSort(int[] arr) {
        // base case: 배열 크기가 1 이하인 경우 그대로 반환
        if (arr.length <= 1) {
            return arr;
        }

        // 배열을 반으로 나누기
        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        // 재귀 호출: 나눈 배열들을 정렬
        int[] sortedLeft = mergeSort(left);
        int[] sortedRight = mergeSort(right);

        // 병합
        return merge(sortedLeft, sortedRight);
    }

    private int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];

        //[1,3],[2,4]
        int i = 0; // left index
        int j = 0; // right index
        int k = 0; // result index

        //[4,6]
        //
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                //3<=4
                //result[0] = 1
                result[k++] = left[i++];
            } else {
                //result[0] = 2
                result[k++] = right[j++];
            }
        }

        // 남아 있는 요소 추가
        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }

    public int[] quickSort(int[] input){
        if(input.length <=1 ) return input;
        int pivot = input[0];
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for(int i = 1;i<input.length;i++){
            if(pivot > input[i]) left.add(input[i]);
            else right.add(input[i]);
        }

        // 재귀적으로 정렬
        int[] sortedLeft = quickSort(listToArray(left));
        int[] sortedRight = quickSort(listToArray(right));

        // 정렬된 left + pivot + 정렬된 right 합치기
        return mergeArrays(sortedLeft, pivot, sortedRight);
    }

    private static int[] listToArray(List<Integer> list) {
        return list.stream().mapToInt(i -> i).toArray();
    }

    // 정렬된 배열 2개와 pivot 하나를 합치는 함수
    private static int[] mergeArrays(int[] left, int pivot, int[] right) {
        int[] result = new int[left.length + 1 + right.length];
        int idx = 0;

        for (int num : left) result[idx++] = num;
        result[idx++] = pivot;
        for (int num : right) result[idx++] = num;

        return result;
    }
}
