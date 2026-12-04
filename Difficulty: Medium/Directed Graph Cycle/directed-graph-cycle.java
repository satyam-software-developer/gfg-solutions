class Solution {
  public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
    int V = adj.size();
    int[] indegree = new int[V];

    for (int i = 0; i < V; i++) {
      for (int node : adj.get(i)) {
        indegree[node]++;
      }
    }

    Queue<Integer> queue = new LinkedList<>();

    for (int i = 0; i < V; i++) {
      if (indegree[i] == 0) {
        queue.offer(i);
      }
    }

    int count = 0;

    while (!queue.isEmpty()) {
      int node = queue.poll();
      count++;

      for (int neighbor : adj.get(node)) {
        indegree[neighbor]--;

        if (indegree[neighbor] == 0) {
          queue.offer(neighbor);
        }
      }
    }

    return count != V;
  }
}