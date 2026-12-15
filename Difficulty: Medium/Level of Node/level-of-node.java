class Solution {
  public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
    int n = adj.size();
    boolean[] visited = new boolean[n];
    Queue<Integer> queue = new LinkedList<>();

    queue.offer(0);
    visited[0] = true;

    int level = 0;

    while (!queue.isEmpty()) {
      int size = queue.size();

      for (int i = 0; i < size; i++) {
        int node = queue.poll();

        if (node == x) {
          return level;
        }

        for (int neighbor : adj.get(node)) {
          if (!visited[neighbor]) {
            visited[neighbor] = true;
            queue.offer(neighbor);
          }
        }
      }

      level++;
    }

    return -1;
  }
}