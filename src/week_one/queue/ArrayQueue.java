package week_one.queue;

public class ArrayQueue {
    private int[] data;     // 큐 저장소
    private int front;      // 큐의 앞(꺼낼 위치)
    private int rear;       // 큐의 뒤(넣을 위치)
    private int size;       // 현재 큐에 들어있는 원소 개수
    private int capacity;   // 큐 용량

    public ArrayQueue(int capacity){
        this.capacity = capacity;
        data = new int[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public void enqueue(int item){
        if(size == capacity) throw new IllegalStateException("Queue is Full");
        data[rear] = item;
        rear++;
        size++;
    }

    public int dequeue(){
        if(isEmpty()) throw new IllegalStateException("Queue is emptuy");
        int item = data[front];
        front++;
        size--;
        return item;
    }
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }
}
