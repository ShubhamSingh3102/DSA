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
    // Inorder of BST is always Sorted
    public void Inorder(TreeNode root,ArrayList<Integer> ans){
        if(root == null){
            return;
        }
        Inorder(root.left,ans);
        ans.add(root.val);
        Inorder(root.right,ans);
    }
    public boolean findTarget(TreeNode root, int k) {
        if(root == null){
            return false;
        }

        ArrayList<Integer> ans = new ArrayList<>();
        Inorder(root,ans);
        int i = 0;
        int j = ans.size() - 1;

        while(i < j){
            if(ans.get(i) + ans.get(j) == k){
                return true;
            }else if(ans.get(i) + ans.get(j) > k){
                j--;
            }else{
                i++;
            }
        }
        return false;
    }
}