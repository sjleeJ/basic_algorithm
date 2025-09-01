package tree;

import tree.node.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class BST0 {
    public static void preorder(TreeNode node){
        if(node == null) return;
        System.out.print(node.key + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public static void inorder(TreeNode node){
        if(node == null) return;
        inorder(node.left);
        System.out.print(node.key+" ");
        inorder(node.right);
    }

    public static void postorder(TreeNode node){
        if(node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.key + " ");
    }

    public static void levelorder(TreeNode node){
        if(node == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(node);
        while(!queue.isEmpty()){
            TreeNode node1 = queue.poll();
            System.out.print(node1.key + " ");
            if(node1.left != null) queue.add(node1.left);
            if(node1.right != null) queue.add(node1.right);
        }
    }
}
