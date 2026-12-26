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
class Tuple{
    TreeNode node;
    int row;
    int col;
    public Tuple(TreeNode node,int row,int col){
        this.node=node;
        this.row=row;
        this.col=col;
    }
}
class Solution {


    public List<List<Integer>> verticalTraversal(TreeNode root) {
        
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map=new TreeMap<>();
        Queue<Tuple> qu=new LinkedList<>();
        qu.offer(new Tuple(root,0,0));

        while(!qu.isEmpty()){
            Tuple tuple=qu.poll();
            TreeNode node = tuple.node;

            int x=tuple.row;
            int y=tuple.col;

            if(!map.containsKey(x)){
                map.put(x,new TreeMap<>());
            }
            if(!map.get(x).containsKey(y)){
                map.get(x).put(y,new PriorityQueue<>());
            }

            map.get(x).get(y).offer(node.val);

            if(node.left!=null){
                qu.offer(new Tuple(node.left,x-1,y+1));
            }
            if(node.right!=null){
                qu.offer(new Tuple(node.right,x+1,y+1));
            }
        }

        List<List<Integer>> res=new ArrayList<>();
        for(TreeMap<Integer,PriorityQueue<Integer>> y : map.values()){
            res.add(new ArrayList<>());
            for(PriorityQueue<Integer> node : y.values()){
                while(!node.isEmpty()){
                    res.get(res.size()-1).add(node.poll());
                }
            }
        }
        return res;

    }
}
