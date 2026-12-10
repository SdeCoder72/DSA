// -------------------------------------- DFS ------------------------------------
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

// Time complexity - O(n²)
// Space complexity - O(n)

class Solution {
    int n;
    private void dfs(int[][] isConnected, int u, boolean[] visited) {
        visited[u] = true;

        for(int v = 0; v < n; v++) {
            if(!visited[v] && isConnected[u][v] == 1) {
                dfs(isConnected, v, visited);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        n = isConnected.length;
        boolean[] visited = new boolean[n];

        int count = 0;
        for(int u = 0; u < n; u++) {
            if(!visited[u]) {
                dfs(isConnected, u, visited);
                count++;
            }
        }
        return count;
    }
}

// ------------------------------------------ BFS ---------------------------------------
// Time complexity - O(n²)
// Space complexity - O(n²)

class Solution {
    int n;
    private void bfs(Map<Integer, List<Integer>> adj, int u, boolean[] visited) {
        visited[u] = true;
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(u);
        while(!queue.isEmpty()) {
            int node = queue.poll();

            for(int v : adj.getOrDefault(node, Collections.emptyList())) {
                if(!visited[v]) {
                    queue.offer(v);
                    visited[v] = true;
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;

        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int u = 0; u < n; u++) {
            for(int v = 0; v<n; v++) {
                if(isConnected[u][v] == 1) {
                    adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
                    adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
                }
            }
        }
        for(int u = 0; u<n; u++) {
            if(!visited[u]) {
                bfs(adj, u, visited);
                count++;
            }
        }
        return count;
    }
}

// Time complexity - O(n²)
// Space complexity - O(n)

class Solution {
    int n;
    private void bfs(int[][] isConnected, int u, boolean[] visited) {
        visited[u] = true;
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(u);
        while(!queue.isEmpty()) {
            int node = queue.poll();

            for(int v = 0; v < n; v++){
                if(!visited[v] && isConnected[node][v] == 1){
                    queue.offer(v);
                    visited[v] = true;
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;

        for(int u = 0; u<n; u++) {
            if(!visited[u]) {
                bfs(isConnected, u, visited);
                count++;
            }
        }
        return count;
    }
}
