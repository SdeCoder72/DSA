// Time complexity - O(V+E)
// Space complexity - O(V)

class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        int[] indegree = new int[V];
        Queue<Integer> queue = new LinkedList<>();
        ArrayList<Integer> result = new ArrayList<>();
        
        for(int u = 0; u < V; u++) {
            for(int v : adj.get(u)) {
                indegree[v]++;
            }
        }
        
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        while(!queue.isEmpty()) {
            int u = queue.poll();
            
            result.add(u);
            
            for(int v : adj.get(u)) {
                indegree[v]--;
                if(indegree[v] == 0) queue.offer(v);
            }
        }
        return result;
    }
}
