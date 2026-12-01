class Solution {
  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();
    boolean[] visited = new boolean[n];

    for (int i = 0; i < n; i++) {
      if (!visited[i]) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] {i, -1});
        visited[i] = true;

        while (!queue.isEmpty()) {
          int[] curr = queue.poll();
          int node = curr[0];
          int parent = curr[1];

          for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
              visited[neighbor] = true;
              queue.offer(new int[] {neighbor, node});
            } else if (neighbor != parent) {
              return true;
            }
          }
        }
      }
    }

    return false;
  }
}