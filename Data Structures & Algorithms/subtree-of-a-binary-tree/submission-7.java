/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {  
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        /*
        idea: iterate through the tree, if the current node is equal to the subroot, consider the current
        node as root and compare
        */
        if (root == null) return false;
        if (root.val == subRoot.val && compare(root, subRoot)) return true;
        else return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean compare(TreeNode root, TreeNode subRoot) {
        if ((root == null && subRoot != null) || (root != null && subRoot == null)) return false;
        else if (root == null && subRoot == null) return true;
        else if (root.val == subRoot.val){  
            return compare(root.left, subRoot.left) && compare(root.right, subRoot.right);
        } 
        else return false;
    }
}
