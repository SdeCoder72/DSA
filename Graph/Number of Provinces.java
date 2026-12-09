// Time complexity - O(n²)
// Space complexity - O(n²)

class Solution {
    private static void dfs(int u, Map<Integer, List<Integer>> adj, boolean[] visited) {
        if(visited[u]) return;

        visited[u] = true;

        for(int v : adj.getOrDefault(u, Collections.emptyList())) {
            if(!visited[v]) {
                dfs(v, adj, visited);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0; i<n; i++) {
            for(int j = 0; j<n; j++) {
                if(isConnected[i][j] == 1) {
                    adj.computeIfAbsent(i, k -> new ArrayList<>()).add(j);
                    adj.computeIfAbsent(j, k -> new ArrayList<>()).add(i);
                }
            }
        }

        int count = 0;
        boolean[] visited = new boolean[n+1];
        for(int u = 0; u<n; u++) {
            if(!visited[u]){
                dfs(u, adj, visited);
                count++;
            }
        }
        return count;
    }
}
