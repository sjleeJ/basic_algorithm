package buffer;

public class CircularBuffer<T> {
    private final T[] buffer;
    private int head;
    private int tail;
    private int count;

    @SuppressWarnings("unchecked")
    public CircularBuffer(int size){
        buffer = (T[]) new Object[size];
    }

    public boolean isFull(){
        return count == buffer.length;
    }

    public  boolean isEmpty(){
        return count == 0;
    }

    public synchronized  void put(T item) throws InterruptedException {
        while(isFull()){
            wait();
        }
        buffer[tail] = item;
        tail = (tail+1) % buffer.length;
        count++;
        notifyAll();
    }

}
