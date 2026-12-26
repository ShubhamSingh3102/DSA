/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    static TreeNode ans = null;
    public int countNodes(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return 0;
        }
        
        int left = countNodes(root.left, p , q);
        int right = countNodes(root.right, p, q);

        int self = 0;
        if(root == p || root == q){
            self = 1;
        }

        int total = self + left + right;

        if(total == 2 && ans == null){
            ans = root;
        }
        return total;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == null || q == null){
            return root;
        }
        // reset for very node
        ans = null;
        countNodes(root, p, q);
        return ans;
    }
}