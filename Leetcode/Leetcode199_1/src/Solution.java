import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null) return List.of();
        List<Integer> ans = new ArrayList<>();
        List<TreeNode> cur = List.of(root);

        while (!cur.isEmpty()) {
            ans.add(cur.getLast().val);
            List<TreeNode> nxt = new ArrayList<>();
            for (TreeNode treeNode : cur) {
                if (treeNode.left != null) nxt.add(treeNode.left);
                if (treeNode.right != null) nxt.add(treeNode.right);
            }
            cur = nxt;
        }
        return ans;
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