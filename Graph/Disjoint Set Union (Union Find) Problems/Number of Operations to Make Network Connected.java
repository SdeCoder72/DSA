// Time complexity - O(n * E)
// Space complexity - O(n)

class Solution {
    private int find(int i, int[] parent) {
        if(i == parent[i]) return i;
        return parent[i] = find(parent[i], parent);
    }
    private void Union(int x, int y, int[] parent, int[] rank) {
        int x_parent = find(x, parent);
        int y_parent = find(y, parent);

        if(x_parent == y_parent) return;
        if(rank[x_parent] > rank[y_parent]){
            parent[y_parent] = x_parent;
        }
        else if(rank[y_parent] > rank[x_parent]) {
            parent[x_parent] = y_parent;
        }
        else {
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
        
    }
    public int makeConnected(int n, int[][] connections) {
        int len = connections.length;
        if(n-1 > len) return -1;

        int[] parent = new int[n];
        int[] rank = new int[n];
        for(int i = 0; i<n; i++) {
            parent[i] = i;
        }

        int component = n;
        for(int[] connection : connections) {
            int u = connection[0];
            int v = connection[1];
            if(find(u, parent) != find(v, parent)){
                Union(u, v, parent, rank);
                component--;
            }
        }
        return component-1;
    }
}
