class Solution {

  static class Node {
    int val, priority, size;
    Node left, right;

    Node(int val, int priority) {
      this.val = val;
      this.priority = priority;
      this.size = 1;
    }
  }

  int getSize(Node node) { return node == null ? 0 : node.size; }

  void update(Node node) {
    if (node != null) {
      node.size = 1 + getSize(node.left) + getSize(node.right);
    }
  }

  Node merge(Node a, Node b) {
    if (a == null)
      return b;
    if (b == null)
      return a;

    if (a.priority > b.priority) {
      a.right = merge(a.right, b);
      update(a);
      return a;
    } else {
      b.left = merge(a, b.left);
      update(b);
      return b;
    }
  }

  Node[] split(Node root, int count) {
    if (root == null)
      return new Node[] {null, null};

    if (getSize(root.left) >= count) {
      Node[] result = split(root.left, count);
      root.left = result[1];
      update(root);
      result[1] = root;
      return result;
    } else {
      Node[] result = split(root.right, count - getSize(root.left) - 1);
      root.right = result[0];
      update(root);
      result[0] = root;
      return result;
    }
  }

  void inorder(Node root, ArrayList<Integer> ans) {
    if (root == null)
      return;

    inorder(root.left, ans);
    ans.add(root.val);
    inorder(root.right, ans);
  }

  public ArrayList<Integer> rotation(int n) {
    Node root = null;
    java.util.Random random = new java.util.Random();

    for (int k = n; k >= 1; k--) {
      root = merge(new Node(k, random.nextInt()), root);

      int size = getSize(root);
      int r = k % size;

      if (r > 0) {
        Node[] parts = split(root, size - r);
        root = merge(parts[1], parts[0]);
      }
    }

    ArrayList<Integer> ans = new ArrayList<>();
    inorder(root, ans);

    return ans;
  }
}