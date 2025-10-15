package week_one.queue;

//정수를 큐에 넣고(enqueue) 먼저 넣은 순서대로 출력하라.
public class q1 {
    private int[] data;
    private int front;
    private int back;
    private int nowSize;
    private int size;

    public q1(int size){
        data = new int[size];
        this.size = size;
        front = 0;
        back = 0;
        nowSize = 0;
    }

    public void enqueue(int item){
        if(nowSize == size) throw new IllegalStateException("큐 다참");
        data[back] = item;
        back++;
        nowSize++;
    }

    public int dequeue(){
        if(isEmpty()) throw new IllegalStateException("큐에 자료 없음");
        int item = data[front];
        front++;
        nowSize--;
        return item;
    }

    public boolean isEmpty(){
        return nowSize==0;
    }

}
