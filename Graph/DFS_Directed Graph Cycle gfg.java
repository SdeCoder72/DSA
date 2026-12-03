// Time complexity - O(V + E)
// Space complexity - O(V)

class Solution {
    private boolean isCycleDFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] inRec) {
        visited[u] = true;
        inRec[u] = true;
        
        for(int v : adj.get(u)) {
            if(!visited[v] && isCycleDFS(v, adj, visited, inRec)){
                return true;
            }
            else if(inRec[v]){
                return true;
            }
        }
        inRec[u] = false;
        return false;
    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        // code here
        int V = adj.size();
        
        boolean[] visited = new boolean[V];
        boolean[] inRec = new boolean[V];
        
        for(int i = 0; i<V; i++) {
            if(!visited[i] && isCycleDFS(i, adj, visited, inRec)) {
                return true;
            }
        }
        return false;
    }
}
