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
    public void fun(TreeNode root, int targetSum, int sum, List<Integer> list, List<List<Integer>> res){
        if(root == null) return;

        sum+= root.val;
        list.add(root.val);
        if(root.left == null && root.right == null){
            if(sum == targetSum){
                res.add(new ArrayList<>(list));
                
            } 
        } else {
                 fun(root.left, targetSum, sum, list, res);
                 fun(root.right, targetSum, sum, list, res);
            }
        list.remove(list.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        fun(root, targetSum, 0, list, res);
        return res;
    }
}