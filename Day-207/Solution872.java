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
    public void collectLeaf(TreeNode root,List<Integer> ds){
        if(root==null){
            return;
        }

        if(isLeaf(root)){
            ds.add(root.val);
            return;
        }

        collectLeaf(root.left,ds);
        collectLeaf(root.right,ds);
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> ds1=new ArrayList<>();
        List<Integer> ds2=new ArrayList<>();
        collectLeaf(root1,ds1);
        collectLeaf(root2,ds2);
        return ds1.equals(ds2);
    }
}
