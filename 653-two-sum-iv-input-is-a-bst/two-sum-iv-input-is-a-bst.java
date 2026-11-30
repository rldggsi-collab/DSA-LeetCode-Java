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
    public boolean fun(TreeNode root, int k, HashSet<Integer> num){
        if(root == null){
            return false;
        }
        
        int b = k - root.val;
        if(num.contains(b)){
            return true;
        }
        num.add(root.val);
        
        return fun(root.left, k, num) ||  fun(root.right, k, num);
    }
    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> num = new HashSet<>();
        return fun(root, k, num);
    }
}