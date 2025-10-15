package week_one.queue;

/**
 * 자바에서 기본적인 Queue(큐) 는 "FIFO (First In First Out)" 구조를 가지는 자료구조예요.
 * 즉, 먼저 들어간 데이터가 먼저 나온다는 특징이 있습니다.
 */
public class MyQueue {
    private int[] data;     // 큐 저장소
    private int front;      // 큐의 앞(꺼낼 위치)
    private int rear;       // 큐의 뒤(넣을 위치)
    private int size;       // 현재 큐에 들어있는 원소 개수
    private int capacity;   // 큐 용량

    public MyQueue(int capacity){
        this.capacity = capacity;
        data = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }
    // 데이터 넣기 (enqueue)
    /**
    큐를 배열로 구현할 때 중요한 문제:
    한쪽 끝(rear)에 계속 데이터가 쌓이면 배열 끝에 도달했을 때 공간이 남아있는데도 못 쓰는 경우가 생김
        → 배열 끝에 도달하면 다시 배열 앞쪽(빈 공간)으로 돌아가서 사용하고 싶음

    원형 구조(circular buffer):
    배열의 끝에 도달하면 0번으로 돌아가서 사용하도록 만드는 방식
    % capacity를 하면 항상 배열 범위 안에 값이 들어감

    예를 들어 capacity가 5일 때:rear = 0, 1, 2, 3, 4 → 5 % 5 = 0 다시 처음 부터 사용 가능
**/
    public void enqueue(int item){
        if(isFull()) throw new IllegalStateException("큐 가득 참");
        rear = (rear+1) % capacity;
        data[rear] = item;
        size++;
    }

    // 데이터 빼기 (dequeue)
    public int dequeue(){
        if(isEmpty()) throw new IllegalStateException("큐 비었음");
        int item = data[front];
        front = (front+1) % capacity;
        size--;
        return item;
    }

    public int peek(){
        if(isEmpty()) throw new IllegalStateException("큐 비었음");
        return data[front];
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

    public void printQueue(){
        System.out.print("Queue: ");
        for(int i=0;i<size;i++) System.out.print(data[(front + i) % capacity] + " ");
        System.out.println();
    }
}
