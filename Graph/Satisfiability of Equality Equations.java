// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    private int find(int i, int[] parent) {
        if(i == parent[i]) return i;
        return parent[i] = find(parent[i], parent);
    }
    private void Union(int x, int y, int[] parent, int[] rank) {
        int x_parent  = find(x, parent);
        int y_parent = find(y, parent);

        if(x_parent == y_parent) return;
        if(rank[x_parent] > rank[y_parent]) {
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
    public boolean equationsPossible(String[] equations) {
        int n = equations.length;
        int[] parent = new int[26];
        int[] rank = new int[26];

        // fill the parent and rank array
        for(int i = 0; i<26; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for(String eq : equations) {
            char sign = eq.charAt(1);
            if(sign == '=') {
                int c1 = eq.charAt(0) - 'a';
                int c2 = eq.charAt(3) - 'a';

                Union(c1, c2, parent, rank);
            }
        }
        for(String eq : equations) {
            char sign = eq.charAt(1);
            if(sign == '!') {
                int c1 = eq.charAt(0) - 'a';
                int c2 = eq.charAt(3) - 'a';

                int c1_parent = find(c1, parent);
                int c2_parent = find(c2, parent);

                if(c1_parent == c2_parent) return false;
            }
        }
        return true;
    }
}
