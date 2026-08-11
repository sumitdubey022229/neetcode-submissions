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
    public boolean isBalanced(TreeNode root) {
        if (root==null)
            return true;
        int  hh = heightBalanced(root);

        return hh!=Integer.MAX_VALUE;
    }

    public int heightBalanced(TreeNode root){
        if(root ==null){
            return 0;
        }
        int left = heightBalanced(root.left);
        int right = heightBalanced(root.right);

        if(left==Integer.MAX_VALUE||right==Integer.MAX_VALUE|| Math.abs(right-left)>1){
            return Integer.MAX_VALUE;
        }
        return Math.max(left,right)+1;
    }
}
