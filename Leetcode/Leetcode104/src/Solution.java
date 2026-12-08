class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        int lDeep = maxDepth(root.left);
        int rDeep = maxDepth(root.right);
        return Math.max(lDeep, rDeep) + 1;
    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}