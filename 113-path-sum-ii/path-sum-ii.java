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
    public void findPath(TreeNode root,int targetSum,ArrayList<Integer> ans,List<List<Integer>> res){
        if(root == null){
            return;
        }

        int sum = 0;
        sum += root.val;
        ans.add(root.val);

        if(root.left == null && root.right == null && sum == targetSum){
            res.add(new ArrayList<>(ans));
        }

        if(root.left != null){
            findPath(root.left, targetSum - sum, ans,res);
        }
        if(root.right != null){
            findPath(root.right, targetSum - sum, ans,res);
        }
        // backtrack
        ans.remove(ans.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();

        if(root == null){
            return res;
        }
        ArrayList<Integer> ans = new ArrayList<>();

        findPath(root,targetSum,ans,res);
        return res;
    }
}