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
    public int maxDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        int cl = maxDepth(root.left);
        int cr = maxDepth(root.right);

        if(root.left == null){
            return 1+cr;
        }
        if(root.right == null){
            return 1+cl;
        }
        return 1+Math.max(cl,cr);

    }
}