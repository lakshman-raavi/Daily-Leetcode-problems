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
    public int maxPathSum(TreeNode root) {
        int[] res=new int[1];
        res[0]=Integer.MIN_VALUE;
        check(root,res);
        return res[0];
    }

    public int check(TreeNode root,int[] res){
        if(root==null){
            return 0;
        }

        int left=Math.max(0,check(root.left,res));
        int right=Math.max(0,check(root.right,res));
        res[0]=Math.max(res[0],(left+right+root.val));

        return root.val+(Math.max(left,right));
    }
}



2 . class Solution {
    public int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = Math.max(0, height(root.left));
        int right = Math.max(0, height(root.right));
        return root.val + Math.max(left, right);
    }

    public int maxPathSum(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int lsum = Math.max(0, height(root.left));
        int rsum = Math.max(0, height(root.right));

        int currsum = root.val + lsum + rsum;

        int left = maxPathSum(root.left);
        int right = maxPathSum(root.right);

        return Math.max(currsum, Math.max(left, right));
    }
}
