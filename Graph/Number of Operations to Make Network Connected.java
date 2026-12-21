// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    private int find(int i, int[] parent) {
        if(i == parent[i]) return i;
        return parent[i] = find(parent[i], parent);
    }
    private void Union(int x, int y, int[] parent, int[] rank) {
        int x_parent = find(x,parent);
        int y_parent = find(y, parent);

        if(x_parent == y_parent) return;

        if(rank[x_parent] > rank[y_parent]) {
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
        int component = n;
        int edges = 0;

        int[] parent = new int[n];
        int[] rank = new int[n];
        for(int i = 0; i<n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
        for(int[] connection : connections) {
            int c1 = connection[0];
            int c2 = connection[1];

            int c1_parent = find(c1, parent);
            int c2_parent = find(c2, parent);

            if(c1_parent == c2_parent) {
                edges++;
            }
            else {
                Union(c1, c2, parent, rank);
                component--;
            }
        }
        return component - 1 <= edges ? component-1 : -1;
    }
}
