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
    public void leafSum(TreeNode root, int sum, int[] res) {
        if (root == null) {
            return;
        }

        sum = sum * 2 + root.val;

        if (isLeaf(root)) {
            res[0] += sum;
            return;
        }

        leafSum(root.left, sum, res);
        leafSum(root.right, sum, res);
    }

    public boolean isLeaf(TreeNode root) {
        return root.left == null && root.right == null;
    }

    public int sumRootToLeaf(TreeNode root) {
        int[] res = new int[1];
        leafSum(root, 0, res);
        return res[0];
    }
}
