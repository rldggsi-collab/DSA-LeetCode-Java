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
        int left = fun(root.left);
        int right = fun(root.right);
        if(left == -1 || right == -1){
            return -1;
        }
        int diff = Math.abs(left - right);
        if(diff > 1){
            return -1;
        }
       
        return 1+Math.max(left,right);
    }
    public boolean isBalanced(TreeNode root) {
       if(fun(root) != -1){
        return true;
       }
       return false;
    }
}