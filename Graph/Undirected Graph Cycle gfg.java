// Time complexity - O(V + E)
// Space complexity - O(V)

class Solution {
    private boolean isCycleGraph(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int parent) {
        visited[u] = true;
        
        for(int v : adj.get(u)) {
            if(v == parent) continue;
            if(visited[v]) return true;
            if(isCycleGraph(v, adj, visited, u)) return true;
        }
        return false;
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int V = adj.size();
        boolean[] visited = new boolean[V];
        for(int i = 0; i < V; i++) {
            if(!visited[i] && isCycleGraph(i, adj, visited, -1)){
                return true;
            }
        }
        return false;
    }
}
