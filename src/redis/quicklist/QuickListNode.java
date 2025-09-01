package redis.quicklist;

public class QuickListNode {
    int[] ziplist; // 단순 배열 (실제로는 압축된 형태)
    QuickListNode prev;
    QuickListNode next;

    QuickListNode(int[] data) {
        this.ziplist = data;
    }
}
