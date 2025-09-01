package sortAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 좌표 정렬 문제 (2차원 배열)
 문제: (x, y) 좌표가 주어질 때, x좌표 기준 오름차순, x가 같다면 y 기준 오름차순 정렬하시오.
 입력: [(3, 4), (1, 2), (1, 1), (2, 2)]
 출력: [(1, 1), (1, 2), (2, 2), (3, 4)]

 */
public class q2 {
    public int[][] bubbleSort(int[][] input){
        int[][] outputs = input.clone();
        for(int i=0;i< outputs.length;i++){
            for(int j=i+1;j<outputs.length;j++){
                if(outputs[i][0] > outputs[j][0]) {
                    int[] values = outputs[i];
                    outputs[i] = outputs [j];
                    outputs[j] = values;
                } else if( outputs [i][0] == outputs[j][0]){
                    if( outputs [i][1] > outputs[j][1]) {
                        int[] values = outputs[i];
                        outputs[i] = outputs [j];
                        outputs[j] = values;
                    }
                }
            }
        }
        return outputs;
    }

    public int[][] selectionSort(int[][] input){
        int[][] outputs = input.clone();
        for(int i=0;i<outputs.length;i++){
            for(int j = i+1;j<outputs.length;j++){
                if(outputs[i][0] > outputs[j][0]) {
                    int[] values = outputs[i];
                    outputs[i] = outputs [j];
                    outputs[j] = values;
                } else if( outputs [i][0] == outputs[j][0]){
                    if( outputs [i][1] > outputs[j][1]) {
                        int[] values = outputs[i];
                        outputs[i] = outputs [j];
                        outputs[j] = values;
                    }
                }
            }
        }
        return outputs;
    }

    public int[][] insertionSort(int[][] input){
        int[][] outputs = input.clone();
        for(int i=1;i<outputs.length;i++){
            int j = i - 1;
            int[] key = outputs[i];
            while (j >= 0 && (key[0] < outputs[j][0] ||
                    (key[0] == outputs[j][0] && key[1] < outputs[j][1]))) {
                outputs[j + 1] = outputs[j];
                j--;
            }
            outputs[j + 1] = key;
        }
        return outputs;
    }

    public int[][] mergeSort(int[][] input){
        if(input.length <= 1) return input;
        int mid = input.length/2;

        int[][] left = Arrays.copyOfRange(input, 0, mid);
        int[][] right = Arrays.copyOfRange(input, mid, input.length);

        int[][] sortedLeft = mergeSort(left);
        int[][] sortedRight = mergeSort(right);
        return merge(sortedLeft, sortedRight);

    }

    private int[][] merge(int[][] left, int[][] right){
        int[][] result = new int[left.length + right.length][2];

        int i=0;
        int j=0;
        int k=0;

        while(i<left.length && j <right.length){
            if (left[i][0] < right[j][0]) {
                result[k++] = left[i++];
            } else if(left[i][0] == right[j][0] && left[i][1] < right[j][1]){
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }

    public int[][] quickSort(int[][] input){
        if(input.length <=1) return input;
        int[] pivot = input[0];
        List<int[]> left = new ArrayList<>();
        List<int[]> right = new ArrayList<>();
        for(int i = 1;i<input.length;i++){
            if(pivot[0] > input[i][0]) left.add(input[i]);
            else if(pivot[0] == input[i][0] && pivot[1] > input[i][1]) left.add(input[i]);
            else right.add(input[i]);
        }
        int[][] sortedLeft = quickSort(listToArray(left));
        int[][] sortedRight = quickSort(listToArray(right));
        return mergeArrays(sortedLeft,pivot,sortedRight);

    }
    private static int[][] listToArray(List<int[]> list) {
        return list.toArray(new int[list.size()][]);
    }

    private static int[][] mergeArrays(int[][] left, int[] pivot, int[][] right) {
        int[][] result = new int[left.length + 1 + right.length][];
        int idx = 0;

        for (int[] value : left) {
            result[idx++] = value;
        }
        result[idx++] = pivot;
        for (int[] ints : right) {
            result[idx++] = ints;
        }

        return result;
    }
}
