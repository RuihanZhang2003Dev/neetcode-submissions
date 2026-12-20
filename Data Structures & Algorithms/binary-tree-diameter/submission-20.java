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
    int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        /*
        idea: the diameter of binary tree is the maxdepth of left substree + maxdepth of right subtree
        so we keep the max global and iterate through all nodes, to check if the diameter is right
        */
        visit(root);
        return max;
    }

    private int visit(TreeNode root) {
        if (root == null) return 0;
        int left = visit(root.left);
        int right = visit(root.right);
        max = Math.max(max, left + right);
        return 1 + Math.max(left, right);
    }

}
