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

    public boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) return true;
        Queue<TreeNode> qu1 = new LinkedList<>();
        Queue<TreeNode> qu2 = new LinkedList<>();
        TreeNode r1=p;
        TreeNode r2=q;
        if((r1==null && r2!=null) || (r1!=null && r2==null)){
            return false;
        }
        qu1.offer(r1);
        qu2.offer(r2);
        while (!qu1.isEmpty() && !qu2.isEmpty()) {
            int size1 = qu1.size();
            int size2=  qu2.size();
            if(size1!=size2){
                return false;
            }
            for (int i = 0; i < size1; i++) {

                if((qu1.peek().left != null && qu2.peek().left == null) || (qu1.peek().left == null && qu2.peek().left!= null)){
                    return false;
                }
                if((qu1.peek().right != null && qu2.peek().right == null) || (qu1.peek().right == null && qu2.peek().right!= null)){
                    return false;
                }
                
                if (qu1.peek().left != null) {
                    qu1.offer(qu1.peek().left);
                }
                if (qu1.peek().right != null) {
                    qu1.offer(qu1.peek().right);
                }
                if (qu2.peek().left != null) {
                    qu2.offer(qu2.peek().left);
                }
                if (qu1.peek().right != null) {
                    qu2.offer(qu2.peek().right);
                }
                if((qu1.peek().val!=qu2.peek().val)){
                    return false;
                }
                qu1.poll();
                qu2.poll(); 
            }
        }

        return qu1.isEmpty() && qu2.isEmpty();
    }
}
