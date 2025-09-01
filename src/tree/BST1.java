package tree;

import tree.node.TreeNode;

//입력: [40,20,60,10,30,50,70], val = 25
public class BST1 {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);  // 새 노드 생성해서 반환
        }
        if(val<root.key) root.left =  insertIntoBST(root.left, val);
        else root.right = insertIntoBST(root.right, val);
        return root;
    }

    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null || root.key == val) return root;
        if(val<root.key) return searchBST(root.left,val);
        else return searchBST(root.right, val);
    }

}
