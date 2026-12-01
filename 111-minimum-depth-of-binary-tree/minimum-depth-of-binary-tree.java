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
    public int fun(TreeNode root){
        if(root == null){
            return 0;
        }
        
       int cl = fun(root.left);
       int cr = fun(root.right);

        if(root.left!=null && root.right!=null){
            int min = 1+Math.min(cl,cr);
            return min;
        }
        if(root.left == null){
            return cr+1;
        }
        if(root.right == null){
            return cl+1;
        }
        return 1;
    }
    public int minDepth(TreeNode root) {
        return fun(root);
    }
}