/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> inorderL = new ArrayList<>();
        List<Integer> preorderL = new ArrayList<>();

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
            inorderL.add(inorder[i]);
            preorderL.add(preorder[i]);
        }
        return build(new TreeNode(preorder[0]), map, preorderL, inorderL);
    }

    private  TreeNode build(TreeNode root, HashMap<Integer, Integer> map, List<Integer> preorder,
            List<Integer> inorder) {
        if (preorder.size() == 1 && inorder.size() == 1)
            return root;

        int index = inorder.indexOf(root.val);
        List<Integer> leftI = inorder.subList(0, index);
        List<Integer> leftP = preorder.subList(1, index + 1 >= preorder.size() ? preorder.size() : index + 1);
        List<Integer> rightI = inorder.subList(index + 1, inorder.size());
        List<Integer> rightP = preorder.subList(index + 1, preorder.size());

        if (leftP.size() > 0) {
            root.left = build(new TreeNode(leftP.get(0)), map, leftP, leftI);
        }

        if (rightP.size() > 0) {
            root.right = build(new TreeNode(rightP.get(0)), map, rightP, rightI);
        }
        return root;
    }
}