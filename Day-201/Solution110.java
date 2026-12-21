1 . /**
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
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }

        int left=1+height(root.left);
        int right=1+height(root.right);

        return Math.max(left,right);
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }

        int lh=height(root.left);
        int rh=height(root.right);

        if(Math.abs(lh-rh)>1){
            return false;
        }

        boolean left=isBalanced(root.left);

        boolean right=isBalanced(root.right);

        return left&right;
    }
}



2. /**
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
    public int check(TreeNode root){
        if(root==null){
            return 0;
        }
        int lc=check(root.left);
        if(lc==-1){
            return -1;
        }
        int rc=check(root.right);

        if(rc==-1){
            return -1;
        }

        if(Math.abs(lc-rc)>1){
            return -1;
        }

        return 1+Math.max(lc,rc);
    }
    public boolean isBalanced(TreeNode root) {
        return check(root)!=-1;
    }
}
