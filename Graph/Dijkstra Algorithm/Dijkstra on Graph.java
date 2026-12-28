// Time complexity - O((V+E) logV)
// Space complexity - O(V+E)

class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> list,
                                       int src) {
        // code here
        int n = list.size();
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for(int u = 0; u<n; u++) {
            adj.put(u, new ArrayList<>());
        }
        for(int u = 0; u<n; u++) {
            for(ArrayList<Integer> arr : list.get(u)){
                int v = arr.get(0);
                int wt = arr.get(1);
                
                adj.get(u).add(new int[]{v, wt});
                adj.get(v).add(new int[]{u, wt});
            }
        }
        
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        pq.offer(new int[]{0, src});
        
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int node = curr[1];
            
            if(d > dist[node]) continue;
            for(int[] edge : adj.getOrDefault(node, Collections.emptyList())) {
                int adjNode = edge[0];
                int wt = edge[1];
                if(d + wt < dist[adjNode]) {
                    dist[adjNode] = d + wt;
                    pq.offer(new int[]{d+wt, adjNode});
                }
            }
        }
        ArrayList<Integer> distance = new ArrayList<>();
        for(int i =0; i<n; i++) {
            distance.add(dist[i]);
        }
        return distance;
    }
}
