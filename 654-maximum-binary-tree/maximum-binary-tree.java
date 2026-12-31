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
    public int maxIndex(int[] nums, int low, int high){
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int idx = low;

        for(int i = low; i <= high; i++){
            if(nums[i] > max){
                max = nums[i];
                idx = i;
            }
        }
        return idx;
    }

    public TreeNode helper(int[] nums, int low, int high){
        if(low > high){
            return null;
        }

        int maxIdx = maxIndex(nums,low,high);

        TreeNode root = new TreeNode(nums[maxIdx]);

        root.left = helper(nums, low, maxIdx-1);
        root.right = helper(nums, maxIdx + 1, high);

        return root;
    }
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        int n = nums.length;
        return helper(nums, 0, n - 1);
    }
}