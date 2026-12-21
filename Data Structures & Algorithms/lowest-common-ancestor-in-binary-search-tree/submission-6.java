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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        /*
        idea: use p and q as boundaries, if current root is in the boundary, then it is a common ancestor
        if not, then go left or right and update boundaries 
        */
        int upper = Math.max(p.val, q.val);
        int lower = Math.min(p.val, q.val);

        // if root too large, go left
        if (root.val > upper) return lowestCommonAncestor(root.left, p, q);
        else if (root.val < lower) return lowestCommonAncestor(root.right, p, q);
        else return root;
        
    }
}
