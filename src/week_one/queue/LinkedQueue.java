package week_one.queue;

/**
 * 일반적으로 내부 클래스(non-static)는 외부 클래스의 인스턴스 참조를 가진다
 * 즉, Node 객체는 LinkedQueue 인스턴스를 가리키는 숨은 참조(LinkedQueue.this)를 가지고 있음
 * 이로 인해 메모리 조금 더 차지, 가비지 컬렉션 시 외부 클래스가 살아있으면 Node도 살아있을 수 있음
 *
 * static 내부 클래스로 선언하면:
 * Node는 LinkedQueue 인스턴스 참조를 가지지 않음
 * 그냥 독립적인 클래스처럼 존재 → 메모리 효율 좋음
 * Node 객체 생성 시 LinkedQueue 참조는 필요 없음
 *
 * private 키워드:
 * 외부에서 Node 클래스 자체에 접근 못함
 * LinkedQueue 내부에서만 사용 가능
 */
public class LinkedQueue {
    private static class Node{
        int value;
        Node next;
        Node(int val) {this.value = val;}
    }

    private Node front;
    private Node rear;
    private int size;

    public void enqueue(int item){
        Node node = new Node(item);
        if(rear != null) rear.next = node;
        rear = node;
        if(front == null) front = rear;
        size++;
    }

    public int dequeue(){
        if(front == null) throw new IllegalStateException("Queue is Empty");
        int val = front.value;
        front = front.next;
        if(front == null) rear = null;
        size--;
        return val;
    }
    public int peek(){
        if (front == null) throw new IllegalStateException("Queue is empty");
        return front.value;
    }
}
