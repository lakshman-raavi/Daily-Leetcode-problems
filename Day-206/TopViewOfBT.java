/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */
class Tuple {
  Node node;
  int row;
  public Tuple(Node node, int row) {
    this.node = node;
    this.row = row;
  }
}
class Solution {
  public ArrayList<Integer> topView(Node root) {
    // code here
    TreeMap<Integer, Integer> map = new TreeMap<>();
    Queue<Tuple> qu = new LinkedList<>();
    qu.offer(new Tuple(root, 0));

    while (!qu.isEmpty()) {
      Tuple tuple = qu.poll();
      Node node = tuple.node;
      int x = tuple.row;
      if (!map.containsKey(x)) {
        map.put(x, node.data);
      }
      if (node.left != null) {
        qu.offer(new Tuple(node.left, x - 1));
      }
      if (node.right != null) {
        qu.offer(new Tuple(node.right, x + 1));
      }
    }

    ArrayList<Integer> res = new ArrayList<>();
    for (Integer node : map.values()) {
        res.add(node);
    }

    return res;
  }
}
