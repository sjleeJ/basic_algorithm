package week_one.queue;

//프린터 대기열을 큐로 구현해보라. (심화)
public class q4 {
    public Object[] data;
    private int front;
    private int back;
    private int size;
    private int nowSize;

    public q4(int size){
        data = new Object[size];
        this.size = size;
        front = 0;
        back = -1;
        nowSize = 0;
    }

    public void enqueue(Object item){
        if(isFull()) throw new IllegalStateException("다참");
        back = (back+1)%size;
        data[back] = item;
        nowSize++;
    }

    public Object dequeue(){
        if(isEmpty()) throw new IllegalStateException(" is empty");
        return data[front];
    }

    public boolean isEmpty(){
        return nowSize == 0;
    }

    public boolean isFull(){
        return nowSize == size;
    }
}
