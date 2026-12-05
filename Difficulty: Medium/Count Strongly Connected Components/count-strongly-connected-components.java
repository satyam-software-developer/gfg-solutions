class Solution {
  public int countSCC(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();
    boolean[] visited = new boolean[n];
    Stack<Integer> stack = new Stack<>();

    for (int i = 0; i < n; i++) {
      if (!visited[i]) {
        dfs1(i, adj, visited, stack);
      }
    }

    ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      rev.add(new ArrayList<>());
    }

    for (int i = 0; i < n; i++) {
      for (int v : adj.get(i)) {
        rev.get(v).add(i);
      }
    }

    Arrays.fill(visited, false);
    int count = 0;

    while (!stack.isEmpty()) {
      int node = stack.pop();

      if (!visited[node]) {
        dfs2(node, rev, visited);
        count++;
      }
    }

    return count;
  }

  private void dfs1(int node, ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited, Stack<Integer> stack) {
    visited[node] = true;

    for (int v : adj.get(node)) {
      if (!visited[v]) {
        dfs1(v, adj, visited, stack);
      }
    }

    stack.push(node);
  }

  private void dfs2(int node, ArrayList<ArrayList<Integer>> rev,
                    boolean[] visited) {
    visited[node] = true;

    for (int v : rev.get(node)) {
      if (!visited[v]) {
        dfs2(v, rev, visited);
      }
    }
  }
}