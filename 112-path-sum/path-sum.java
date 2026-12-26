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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null){
            return false;
        }

        int sum = 0;
        sum += root.val;

        if (root.left == null && root.right == null && sum == targetSum) {
            return true;
        }

        boolean leftCheck = false;
        boolean rightCheck = false;

        if(root.left != null){
            leftCheck = hasPathSum(root.left, targetSum - sum);
        }
        if(root.right != null){
            rightCheck = hasPathSum(root.right, targetSum - sum);
        }

        return leftCheck || rightCheck;
    }
}