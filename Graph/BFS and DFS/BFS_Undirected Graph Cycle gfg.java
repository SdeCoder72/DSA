// Time complexity - O(V + E)
// Space complexity - O(V)

class Solution {
  public class Pair {
    int node;
    int parent;

    Pair(int node, int parent) {
      this.node = node;
      this.parent = parent;
    }
  }
  private boolean isCycleBFS(int u, ArrayList<ArrayList<Integer>> adj,
                             boolean[] visited) {
    Queue<Pair> queue = new LinkedList<>();
    queue.offer(new Pair(u, -1));
    visited[u] = true;

    while (!queue.isEmpty()) {
      Pair current = queue.poll();

      int source = current.node;
      int parent = current.parent;

      for (int v : adj.get(source)) {
        if (v == parent)
          continue;
        if (visited[v])
          return true;
        visited[v] = true;
        queue.offer(new Pair(v, source));
      }
    }
    return false;
  }
  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    int V = adj.size();
    boolean[] visited = new boolean[V];

    for (int i = 0; i < V; i++) {
      if (!visited[i] && isCycleBFS(i, adj, visited)) {
        return true;
      }
    }
    return false;
  }
}
