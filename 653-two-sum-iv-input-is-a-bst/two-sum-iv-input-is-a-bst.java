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
    public TreeNode getSmall(){
        if(asc.isEmpty()){
            return null;
        }

        TreeNode small = asc.peek();
        asc.pop();

        TreeNode rightChild = small.right;

        while(rightChild != null){
            asc.push(rightChild);
            rightChild = rightChild.left;
        }

        return small;
    }

    public TreeNode getBig(){
        if(desc.isEmpty()){
            return null;
        }

        TreeNode big = desc.peek();
        desc.pop();

        TreeNode leftChild = big.left;

        while(leftChild != null){
            desc.push(leftChild);
            leftChild = leftChild.right;
        }
        return big;
    }
    // Inorder of BST is always Sorted
    // public void Inorder(TreeNode root,ArrayList<Integer> ans){
    //     if(root == null){
    //         return;
    //     }
    //     Inorder(root.left,ans);
    //     ans.add(root.val);
    //     Inorder(root.right,ans);
    // }
    Stack<TreeNode> asc = new Stack<>();
    Stack<TreeNode> desc = new Stack<>();
    public boolean findTarget(TreeNode root, int k) {
        if(root == null){
            return false;
        }

        // ArrayList<Integer> ans = new ArrayList<>();
        // Inorder(root,ans);
        // int i = 0;
        // int j = ans.size() - 1;

        // while(i < j){
        //     if(ans.get(i) + ans.get(j) == k){
        //         return true;
        //     }else if(ans.get(i) + ans.get(j) > k){
        //         j--;
        //     }else{
        //         i++;
        //     }
        // }
        // return false;

        TreeNode t = root;

        while(t != null){
            asc.push(t);
            t = t.left;
        }

        t = root;

        while(t != null){
            desc.push(t);
            t = t.right;
        }

        TreeNode i = getSmall();
        TreeNode j = getBig();

        while(i != null && j != null && i != j && i.val < j.val){
            int sum = i.val + j.val;

            if(sum == k){
                return true;
            }
            if(sum > k){
                j = getBig();
            }else{
                i = getSmall();
            }
        }
        return false;
    }
}