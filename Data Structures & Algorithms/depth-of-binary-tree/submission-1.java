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

    private int findMaxDepth(TreeNode root, int d) {
        if (root == null) return d;
        return Integer.max(findMaxDepth(root.left, d+1), findMaxDepth(root.right, d+1));
    }

    public int maxDepth(TreeNode root) {
        int depth = 0;
        return findMaxDepth(root, depth);
    }
}
