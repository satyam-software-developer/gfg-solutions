class Solution {
  public boolean isTree(int V, int[][] edges) {
    if (edges.length != V - 1) {
      return false;
    }

    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

    for (int i = 0; i < V; i++) {
      adj.add(new ArrayList<>());
    }

    for (int[] edge : edges) {
      adj.get(edge[0]).add(edge[1]);
      adj.get(edge[1]).add(edge[0]);
    }

    boolean[] visited = new boolean[V];
    Queue<Integer> queue = new LinkedList<>();

    queue.offer(0);
    visited[0] = true;

    int count = 0;

    while (!queue.isEmpty()) {
      int node = queue.poll();
      count++;

      for (int neighbor : adj.get(node)) {
        if (!visited[neighbor]) {
          visited[neighbor] = true;
          queue.offer(neighbor);
        }
      }
    }

    return count == V;
  }
}