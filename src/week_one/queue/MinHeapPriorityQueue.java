package week_one.queue;

import java.util.ArrayList;

//우선순위 큐
public class MinHeapPriorityQueue {
    private ArrayList<Integer> heap = new ArrayList<>();

    private void swap(int i, int j){
        int tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }

    public void enqueue(int val){
        heap.add(val);
        int i = heap.size() - 1;
        while(i>0){
            int parent = (i-1)/2;
            if(heap.get(parent)<= heap.get(i)) break;
            swap(i, parent);
            i = parent;
        }
    }
}
