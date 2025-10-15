package week_one.queue;

//큐를 이용해 선입선출 방식의 대기열을 시뮬레이션하라.
//예: [사람1, 사람2, 사람3] → 들어간 순서대로 나온다
public class q2 {
    private String[] data;
    private int front;
    private int back;
    private int nowSize;
    private int size;

    public q2(int size){
        data = new String[size];
        this.size = size;
        nowSize = 0;
        front=0;
        back = 0;
    }

    public void enqueue(String item){
        if(nowSize == size) throw new IllegalStateException("큐 다참");
        data[back] = item;
        back++;
        nowSize++;
    }

    public String dequeue(){
        if(isEmpty()) throw new IllegalStateException("큐에 자료 없음");
        String item = data[front];
        front++;
        nowSize--;
        return item;
    }

    public boolean isEmpty(){
        return nowSize==0;
    }
}
