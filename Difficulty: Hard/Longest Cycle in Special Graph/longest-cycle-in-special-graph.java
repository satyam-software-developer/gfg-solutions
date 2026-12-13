class Solution {
  public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
    int n = adj.size();
    int[] visited = new int[n];
    int[] path = new int[n];
    Arrays.fill(path, -1);

    int time = 0;
    int ans = -1;

    for (int i = 0; i < n; i++) {
      if (visited[i] != 0) {
        continue;
      }

      int curr = i;

      while (curr != -1 && visited[curr] == 0) {
        visited[curr] = 1;
        path[curr] = time++;

        if (adj.get(curr).isEmpty()) {
          curr = -1;
        } else {
          curr = adj.get(curr).get(0);
        }
      }

      if (curr != -1 && visited[curr] == 1) {
        ans = Math.max(ans, time - path[curr]);
      }

      curr = i;
      while (curr != -1 && visited[curr] == 1) {
        visited[curr] = 2;

        if (adj.get(curr).isEmpty()) {
          curr = -1;
        } else {
          curr = adj.get(curr).get(0);
        }
      }
    }

    return ans;
  }
}