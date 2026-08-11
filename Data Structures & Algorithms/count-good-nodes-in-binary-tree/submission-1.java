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
    int[] res = new int[]{0};

    public int goodNodes(TreeNode root) {
        if(root==null)
            return 0;
            count(root,Integer.MIN_VALUE,res);
        return res[0];
    }

    public void count(TreeNode root,int max,int[] res){
        if(root==null)
            return;

        if(root.val>=max){
            res[0]++;
        }
        max = Math.max(max,root.val);
        count(root.left,max,res);
        count(root.right,max,res);
    }
    
}