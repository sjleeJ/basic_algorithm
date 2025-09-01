package redis.quicklist;

public class QuickList {
    QuickListNode head;
    QuickListNode tail;

    public void add(int[] data){
        QuickListNode node = new QuickListNode(data);
        if(head == null){
            head = tail = node;
        } else {
            tail.next = node;
            tail.prev = tail;
            tail = node;
        }
    }

    public void print() {
        QuickListNode curr = head;
        while(curr != null){
            System.out.print("[");
            for(int v: curr.ziplist) System.out.print(v+" ");
            System.out.print("]->");
            curr = curr.next;
        }
        System.out.println("null");
    }
}
