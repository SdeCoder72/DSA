// Time complexity - O(V + E)
// Space complexity - O(V)

class Solution {
    void dfs(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> st) {
        visited[u] = true;
        
        // Insert children first
        for(int v : adj.get(u)) {
            if(!visited[v]) {
                dfs(v, adj, visited, st);
            }
        }
        
        // Insert parent at last;
        st.push(u);
    }
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        
        boolean[] visited = new boolean[V];
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i<V; i++) {
            if(!visited[i]) {
                dfs(i, adj, visited, st);
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>();
        while(!st.isEmpty()) {
            result.add(st.pop());
        }
        
        return result;
    }
}
