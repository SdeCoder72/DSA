// Time complexity - O(V*E)
// Space complexity - O(V)

class Solution {
    int defaultValue = 100000000;
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {
        // code here
        int[] dist = new int[V];
        Arrays.fill(dist, defaultValue);
        dist[src] = 0;
        for(int i = 0; i<V; i++){
            boolean flag = false;
            for(int[] edge : edges){
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];
                
                if(dist[u] == defaultValue) continue;
                if(dist[u] + wt < dist[v]){
                    dist[v] = dist[u] + wt;
                    flag = true;
                }
            }
            if(!flag) break;
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
                
            if(dist[u] == defaultValue) continue;
            if(dist[u] + wt < dist[v]){
                ArrayList<Integer> d = new ArrayList<>();
                d.add(-1);
                return d;
            }
        }
        ArrayList<Integer> distance = new ArrayList<>();
        for(int i = 0; i< V; i++){
            distance.add(dist[i]);
        }
        return distance;
    }
}
