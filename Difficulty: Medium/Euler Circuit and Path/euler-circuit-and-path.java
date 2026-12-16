class Solution {
  public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();
    int odd = 0;
    boolean[] visited = new boolean[n];

    int start = -1;

    for (int i = 0; i < n; i++) {
      if (adj.get(i).size() % 2 != 0) {
        odd++;
      }

      if (!adj.get(i).isEmpty()) {
        start = i;
      }
    }

    if (start == -1) {
      return 2;
    }

    Queue<Integer> q = new LinkedList<>();
    q.offer(start);
    visited[start] = true;

    while (!q.isEmpty()) {
      int u = q.poll();

      for (int v : adj.get(u)) {
        if (!visited[v]) {
          visited[v] = true;
          q.offer(v);
        }
      }
    }

    for (int i = 0; i < n; i++) {
      if (!adj.get(i).isEmpty() && !visited[i]) {
        return 0;
      }
    }

    if (odd == 0) {
      return 2;
    }

    if (odd == 2) {
      return 1;
    }

    return 0;
  }
}