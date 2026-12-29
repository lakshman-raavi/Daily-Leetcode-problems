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
    public boolean isLeaf(TreeNode root) {
        return root.left == null && root.right == null;
    }
    public void isDeepLeaf(TreeNode root, int[] res, int maxdepth, int level) {
        if (root == null) {
            return;
        }
        if (level == maxdepth) {
            res[0] += root.val;
        }
        isDeepLeaf(root.left, res, maxdepth, level + 1);
        isDeepLeaf(root.right, res, maxdepth, level + 1);
    }

    public int depth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = depth(root.left);
        int right = depth(root.right);

        return 1 + Math.max(left, right);
    }

    public int deepestLeavesSum(TreeNode root) {
        if (root == null) {
            return 0;
        }

        if (isLeaf(root)) {
            return root.val;
        }
        int maxdepth = depth(root);
        int[] res = new int[1];
        res[0] = 0;
        isDeepLeaf(root, res, maxdepth-1, 0);
        return res[0];

    }
}
