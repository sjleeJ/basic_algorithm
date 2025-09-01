package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class q4 {
    public int[] mergeAndSort(int[] input1, int[] input2){
        // 두 배열을 하나의 mergeSort에 넣어 처리
        int[] combined = new int[input1.length + input2.length];
        System.arraycopy(input1, 0, combined, 0, input1.length);
        System.arraycopy(input2, 0, combined, input1.length, input2.length);

        return mergeSort(combined);
    }
    public int[] mergeSort(int[] input){
        if(input.length<=1) return input;
        int mid = input.length/2;
        int[] left = Arrays.copyOfRange(input, 0, mid);
        int[] right = Arrays.copyOfRange(input, mid, input.length);

        int[] sortedLeft = mergeSort(left);
        int[] sortedRight = mergeSort(right);

        return merge(sortedLeft, sortedRight);

    }

    public int[] merge(int[] left,int[] right){
        int[] result = new int[left.length+right.length];

        int i=0;
        int j=0;
        int k=0;

        while(i<left.length && j<right.length){
            if(left[i]<=right[j]){
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while(i< left.length) result[k++] = left[i++];
        while(j<right.length) result[k++] = right[j++];
        return result;
    }
}
