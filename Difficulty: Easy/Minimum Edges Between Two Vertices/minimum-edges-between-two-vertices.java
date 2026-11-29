class Solution {
  public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
    int n = adj.size();
    boolean[] visited = new boolean[n];
    Queue<Integer> queue = new LinkedList<>();
    int[] dist = new int[n];

    Arrays.fill(dist, -1);

    queue.offer(u);
    visited[u] = true;
    dist[u] = 0;

    while (!queue.isEmpty()) {
      int node = queue.poll();

      if (node == v) {
        return dist[node];
      }

      for (int neighbor : adj.get(node)) {
        if (!visited[neighbor]) {
          visited[neighbor] = true;
          dist[neighbor] = dist[node] + 1;
          queue.offer(neighbor);
        }
      }
    }

    return -1;
  }
}