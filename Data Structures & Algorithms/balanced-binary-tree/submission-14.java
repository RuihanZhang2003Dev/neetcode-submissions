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
    boolean isBalan = true;
    public boolean isBalanced(TreeNode root) {
        /*
        idea: iterate through tree and get the maxDepth of left and right, if right - left > 1 then 
        return false;
        */
        maxDepth(root);
        return isBalan;
    }

    private int maxDepth(TreeNode root) {
        if (root == null || !isBalan) return 0;
        int left= maxDepth(root.left);
        int right = maxDepth(root.right);
        if (Math.abs(right - left) > 1) isBalan = false;
        return 1 + Math.max(left, right);
    }
}
