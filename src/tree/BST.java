package tree;


import tree.node.TreeNode;

public class BST {
    public TreeNode insert(TreeNode root, int key){
        if(root == null) return new TreeNode(key);
        if(key<root.key) root.left = insert(root.left, key);
        else if(key > root.key) root.right = insert(root.right, key);
        return root;
    }
    public TreeNode search(TreeNode root, int key){
        if(root == null || root.key == key) return root;
        if(key < root.key) return search(root.left, key);
        else return search(root.right, key);
    }
    public void inorder(TreeNode root){
        if(root != null){
            inorder(root.left);
            System.out.println(root.key + " ");
            inorder(root.right);
        }
    }
}
