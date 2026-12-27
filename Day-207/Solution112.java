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
    public boolean isLeaf(TreeNode root){
        return root.left==null && root.right==null;
    }
    public boolean rootToLeaf(TreeNode root,int sum,int tar){
        if(root==null){
            return false;
        }
        sum+=root.val;
        if(isLeaf(root)){
            return sum==tar;
        }
        boolean left=rootToLeaf(root.left,sum,tar);
        boolean right=rootToLeaf(root.right,sum,tar);
        if(left || right){
            return true;
        }
        sum-=root.val;
        return left || right;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return rootToLeaf(root,0,targetSum);  
    }
}
