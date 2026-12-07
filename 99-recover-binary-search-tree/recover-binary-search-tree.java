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
    private TreeNode g1f, g1s, g2f, g2s,prev = null;

    int galat = 0;
    public void fun(TreeNode root){
        if(root == null) return;
        fun(root.left);
        
        if(prev!=null && prev.val>root.val){
            if(galat == 0){
                g1f = prev;
                g1s = root;
                galat++;
            } else{
                g2f = prev;
                g2s = root;
                galat++;
            }
        }
        prev = root;
        fun(root.right);
    }
    public void recoverTree(TreeNode root) {
        
        fun(root);
        if(galat == 1){
            int temp = g1f.val;
            g1f.val = g1s.val;
            g1s.val = temp;
        } else{
             int temp = g1f.val;
            g1f.val = g2s.val;
            g2s.val = temp;
        }
    }
}