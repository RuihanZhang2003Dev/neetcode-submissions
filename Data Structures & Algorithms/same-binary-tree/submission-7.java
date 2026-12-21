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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // idea: check if only one of them is empty, if so, return false, then check if both of them are 
        // empty, that returns true, otherwise we check if p and qs value matches, if so, we proceed to
        // checking their children
        return compare(p, q);
    }

    private boolean compare(TreeNode p, TreeNode q) {
        if ((p== null && q != null) || (p != null && q == null)) return false;
        else if (p == null && q == null) return true;
        else {
            if (p.val == q.val) return compare(p.left, q.left) && compare(p.right, q.right);
            else return false;
        }
    }

    
}
