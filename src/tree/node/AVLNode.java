package tree.node;

public class AVLNode {
    public int key;
    public AVLNode left, right;
    public int height;

    AVLNode(int key){
        this.key = key;
        left = right = null;
        height = 1;
    }

}
