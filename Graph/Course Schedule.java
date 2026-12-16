// Approach 01 (using BFS)
// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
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
            if(indegree[i] == 0) {
                queue.offer(i);
            }
        }
        int count = 0;
        while(!queue.isEmpty()) {
            int u = queue.poll();
            count++;

            for(int v : adj.getOrDefault(u, Collections.emptyList())) {
                indegree[v]--;
                if(indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        if(count == n) return true;
        return false;
    }
}

// Approach 02 (using DFS)
// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    private boolean dfs(int u, Map<Integer, List<Integer>> adj, boolean[] visited, boolean[] inRec) {
        visited[u] = true;
        inRec[u] = true;

        for(int v : adj.getOrDefault(u, Collections.emptyList())){
            if(!visited[v] && dfs(v, adj, visited, inRec)){
                return true;
            }
            else if(inRec[v] == true){
                return true;
            }
        }
        inRec[u] = false;
        return false;
    }
    public boolean canFinish(int n, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        boolean[] visited = new boolean[n];
        boolean[] inRec = new boolean[n];

        for(int[] node : prerequisites){
            int u = node[1];
            int v = node[0];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            
        }

        for(int i = 0; i<n; i++){
            if(dfs(i, adj, visited, inRec) == true){
                return false;
            }
        }
        return true;
    }
}
