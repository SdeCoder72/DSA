// Approach - 01 (Using BFS)
// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    public int[] findOrder(int n, int[][] prerequisites) {
        int[] result = new int[n];
        if(n == 1) return result; 
        Map<Integer, List<Integer>> adj = new HashMap<>();
        int[] indegree = new int[n];

        for(int[] node : prerequisites){
            int u = node[1];
            int v = node[0];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            indegree[v]++;
        }
        Queue<Integer> queue = new LinkedList<>();
        for(int i = 0; i<n; i++) {
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        int i = 0;
        while(!queue.isEmpty()) {
            int u = queue.poll();

            result[i++] = u;

            for(int v : adj.getOrDefault(u, Collections.emptyList())) {
                indegree[v]--;
                if(indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        if(i != n) return new int[0];
        return result;
    }
}

// Approach - 02 (Using DFS)
// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    boolean isCycle;
    void dfs(int u, Map<Integer, List<Integer>> adj, Stack<Integer> st, boolean[] inRec, boolean[] visited) {
        visited[u] = true;
        inRec[u] = true;

        for(int v : adj.getOrDefault(u, Collections.emptyList())) {
            if(inRec[v]){
                isCycle = true;
                return;
            }
            if(!visited[v]){
                dfs(v, adj, st, inRec, visited);
            }
        }

        st.push(u);
        inRec[u] = false;
    }
    public int[] findOrder(int n, int[][] prerequisites) {
        if(n == 1) return new int[1];
        boolean[] inRec = new boolean[n];
        boolean[] visited = new boolean[n];
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Stack<Integer> st = new Stack<>();

        for(int[] node : prerequisites) {
            int u = node[1];
            int v = node[0];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        }
        isCycle = false;
        for(int i = 0; i<n; i++) {
            
            if(!visited[i]) {
                dfs(i, adj, st, inRec, visited);
            }
        }
        if(isCycle) {
            return new int[0];
        }

        int[] result = new int[n];
        int i = 0;
        while(!st.isEmpty()) {
            result[i++] = st.pop();
        }
        return result;
    }
}
