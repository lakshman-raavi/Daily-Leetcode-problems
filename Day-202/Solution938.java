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
    public int calsum(TreeNode root,int low,int high,int[] sum){
        if(root==null){
            return 0;
        }
        int left=calsum(root.left,low,high,sum);
        int right=calsum(root.right,low,high,sum);
        sum[0]=(root.val>=low && root.val<=high)?(sum[0]+root.val):sum[0];
        return root.val;
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        if(root==null){
            return 0;
        }
        int[] sum=new int[1];
        sum[0]=0;
        calsum(root,low,high,sum);
        return sum[0];
    }
}
