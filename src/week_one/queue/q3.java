package week_one.queue;

//원형 큐(circular queue)를 구현하라. (심화)
public class q3 {
    private int[] data;
    private int front;
    private int back;
    private int size;
    private int nowSize;

    public q3(int size){
        data = new int[size];
        this.size = size;
        front = 0;
        back = -1;
        nowSize = 0;
    }

    public void enqueue(int item){
        if(isFull()) throw new IllegalStateException("다 찼어");
        back = (back+1) % size;
        data[back] = item;
        nowSize++;
    }

    public int dequeue(){
        if(isEmpty()) throw new IllegalStateException("비어있어");
        int item = data[front];
        front = (front+1)%size;
        nowSize--;
        return item;
    }

    public boolean isEmpty(){
        return nowSize == 0;
    }

    public boolean isFull(){
        return nowSize == size;
    }
}
