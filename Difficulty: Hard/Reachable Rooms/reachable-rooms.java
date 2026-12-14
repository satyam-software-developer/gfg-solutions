class Solution {
  int reachableRooms(int n, int gates[][]) {
    ArrayList<Integer>[] adj = new ArrayList[n + 1];
    ArrayList<Integer>[] rev = new ArrayList[n + 1];

    for (int i = 1; i <= n; i++) {
      adj[i] = new ArrayList<>();
      rev[i] = new ArrayList<>();
    }

    for (int[] edge : gates) {
      adj[edge[0]].add(edge[1]);
      rev[edge[1]].add(edge[0]);
    }

    boolean[] visited = new boolean[n + 1];
    int[] order = new int[n];
    int[] iter = new int[n + 1];
    int[] stack = new int[n + 1];
    int idx = 0;

    for (int i = 1; i <= n; i++) {
      if (visited[i])
        continue;

      int top = 0;
      stack[top++] = i;
      visited[i] = true;

      while (top > 0) {
        int u = stack[top - 1];

        if (iter[u] < adj[u].size()) {
          int v = adj[u].get(iter[u]++);

          if (!visited[v]) {
            visited[v] = true;
            stack[top++] = v;
          }
        } else {
          order[idx++] = u;
          top--;
        }
      }
    }

    int[] comp = new int[n + 1];
    int[] size = new int[n + 1];
    Arrays.fill(comp, -1);

    int components = 0;

    for (int i = idx - 1; i >= 0; i--) {
      int start = order[i];

      if (comp[start] != -1)
        continue;

      int top = 0;
      stack[top++] = start;
      comp[start] = components;

      while (top > 0) {
        int u = stack[--top];
        size[components]++;

        for (int v : rev[u]) {
          if (comp[v] == -1) {
            comp[v] = components;
            stack[top++] = v;
          }
        }
      }

      components++;
    }

    boolean[] out = new boolean[components];

    for (int[] edge : gates) {
      int u = comp[edge[0]];
      int v = comp[edge[1]];

      if (u != v) {
        out[u] = true;
      }
    }

    int sinkCount = 0;
    int answer = 0;

    for (int i = 0; i < components; i++) {
      if (!out[i]) {
        sinkCount++;
        answer = size[i];
      }
    }

    return sinkCount == 1 ? answer : 0;
  }
}