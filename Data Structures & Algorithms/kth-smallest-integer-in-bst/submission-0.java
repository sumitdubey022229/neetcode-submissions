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
    public int kthSmallest(TreeNode root, int k) {
        if(root==null)
            return -1 ;
        return  helper(root,k);
    }
    int c=0;
    public int helper(TreeNode root,int k){
        // System.out.println(" root  start "+(root==null?"null":root.val)+" k "+k);
        if(root==null){
            return -1;
        }
        int val = helper(root.left,k);
        // System.out.println("left "+(root.left==null?"null":root.left.val)+" k "+k +" val "+val);

        if(val!=-1)
            return val;
        c++;
        if(k==c)
            return root.val;
        return helper(root.right,k);
    }
}