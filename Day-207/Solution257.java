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
        return (root.left==null && root.right==null);
    }
    public void rootToLeaf(TreeNode root,List<List<Integer>> res,List<Integer> ds){
        if(root==null){
            return ;
        }
        ds.add(root.val);
        if(isLeaf(root)){
            res.add(new ArrayList<>(ds));
        }
        else{
        rootToLeaf(root.left,res,ds);
        rootToLeaf(root.right,res,ds);
        }
        ds.remove(ds.size()-1);

    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<List<Integer>> res=new ArrayList<>();
        rootToLeaf(root,res,new ArrayList<>());
        List<String> ans=new ArrayList<>();
        for(List<Integer> i : res){
            StringBuilder sb=new StringBuilder();
            for(int j=0;j<i.size();j++){
                sb.append(i.get(j));
                if(j!=(i.size()-1)){
                    sb.append("->");
                }
            }
            ans.add(sb.toString());
        }
        return ans;
    }
}
