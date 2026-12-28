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
    public void rootToLeaf(TreeNode root,List<List<Integer>> res,List<Integer> ds,int sum,int tar){
        if(root==null){
            return ;
        }

        sum+=root.val;
        ds.add(root.val);
        if(sum==tar && isLeaf(root)==true){
            res.add(new ArrayList<>(ds));
        }

        rootToLeaf(root.left,res,ds,sum,tar);
        rootToLeaf(root.right,res,ds,sum,tar);

        sum-=root.val;
        ds.remove(ds.size()-1);

    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res=new ArrayList<>();
        rootToLeaf(root,res,new ArrayList<>(),0,targetSum);
        return res;
    }
}
