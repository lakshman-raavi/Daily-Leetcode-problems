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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res=new ArrayList<>();
        if(root==null){
            return res;
        }
        Queue<TreeNode> qu=new LinkedList<>();
        qu.offer(root);
        while(!qu.isEmpty()){
            double sum=0;
            int size=qu.size();
            for(int i=0;i<size;i++){
                if(qu.peek().left!=null){
                    qu.offer(qu.peek().left);
                }
                if(qu.peek().right!=null){
                    qu.offer(qu.peek().right);
                }
                sum+=(qu.poll().val);
            }
            res.add((double) sum / size);
        }
        return res;
    }
    
}
