// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    private int find(int i, int[] parent) {
        if(i == parent[i]) return i;
        
        return parent[i] = find(parent[i], parent);
    }
    private void Union(int x, int y, int[] parent, int[] rank) {
        int x_parent = find(x, parent);
        int y_parent = find(y, parent);
        
        if(x_parent == y_parent) return;
        if(rank[x_parent] > rank[y_parent]) {
            parent[y_parent] = x_parent;
        }
        else if(rank[y_parent] > rank[x_parent]){
            parent[x_parent] = y_parent;
        }
        else {
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }
    public boolean detectCycle(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] parent = new int[n];
        int[] rank = new int[n];
        
        for(int i = 0; i<n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
        
        for(int u = 0; u<n; u++) {
            for(int v : adj.get(u)) {
                
                if(u <= v){
                    int u_parent = find(u, parent);
                    int v_parent = find(v, parent);
                
                    if(u_parent == v_parent) return true;
                    Union(u, v, parent, rank);
                }
            }
        }
        return false;
    }
}
