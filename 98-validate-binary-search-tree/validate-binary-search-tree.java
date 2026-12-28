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
    ArrayList<Integer> arr = new ArrayList<>();
    boolean isSorted = true;
    public void InOrder(TreeNode root){
        if(root == null){
            return;
        }
        InOrder(root.left);
        arr.add(root.val);
        InOrder(root.right);
    }
    public boolean isValidBST(TreeNode root) {
        if(root == null){
            return true;
        }
        InOrder(root);
        for(int i = 1; i < arr.size(); i++){
            if(arr.get(i) <= arr.get(i-1)){
                isSorted = false;
                break;
            }
        }
        return isSorted;
    }
}