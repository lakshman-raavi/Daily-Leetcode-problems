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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> qu = new LinkedList<>();
        if (root == null) {
            return res;
        }
        int flag = 0;
        qu.offer(root);
        while (!qu.isEmpty()) {
            
            int size = qu.size();
            Integer[] temp=new Integer[size];

            for (int i = 0; i < size; i++) {
                TreeNode node = qu.poll();
                int idx=(flag==0)?i:(size-i-1);
                temp[idx]=node.val;
                if (node.left != null) {
                    qu.offer(node.left);
                }
                if (node.right != null) {
                    qu.offer(node.right);
                }
            }
            flag=(flag==0)?1:0;
            res.add(Arrays.asList(temp));
        }
        return res;
    }
}
