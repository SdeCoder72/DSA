class Solution {
    int[] parent;
    int[] rank;
    private int find(int i) {
        if(parent[i] == i) return i;
        return parent[i] = find(parent[i]);
    }
    private void Union(int x, int y) {
        int x_parent = find(x);
        int y_parent = find(y);
        if(x_parent == y_parent) return;
        if(rank[x_parent] > rank[y_parent]){
            parent[y_parent] = x_parent;
        }
        else if(rank[x_parent] < rank[y_parent]) {
            parent[x_parent] = y_parent;
        }
        else {
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }
    public int kruskalMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n = adj.size();
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i<n; i++) {
            parent[i] = i;
        }
        
        // edges list {u, v, w};
        List<int[]> edges = new ArrayList<>();
        for(int u = 0; u<n; u++) {
            for(ArrayList<Integer> curr : adj.get(u)) {
                int v = curr.get(0);
                int wt = curr.get(1);
                
                edges.add(new int[]{u, v, wt});
            }
        }
        
        // sort the edges list by wt in acending order
        edges.sort((a, b) -> Integer.compare(a[2], b[2]));
        
        // kruskal's algo
        int sum = 0;
        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            
            if(find(u) != find(v)){
                Union(u, v);
                sum += wt;
            }
        }
        return sum;
    }
}
