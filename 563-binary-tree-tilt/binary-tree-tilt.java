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
    public int getSum(TreeNode root){
        if(root == null){
            return 0;
        }
        return root.val + getSum(root.left) + getSum(root.right);
    }
    public int findTilt(TreeNode root) {
        if(root == null){
            return 0;
        }
        
        int sum = 0;

        if(root.left == null && root.right == null){
            return 0;
        }

        int left = getSum(root.left);
        int right = getSum(root.right);

        sum += Math.abs(left - right);

        return sum + findTilt(root.left) + findTilt(root.right);
    }
}