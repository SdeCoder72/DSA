// Time complexity - O((V+E) log V)
// Space complexity - O(V)

class Solution {
    public int networkDelayTime(int[][] times, int n, int src) {
        HashMap<Integer, List<int[]>> adj = new HashMap<>();
        for(int[] time : times){
            int u = time[0];
            int v = time[1];
            int wt = time[2];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(new int[]{v, wt});
            // All the pairs (ui, vi) are unique. (i.e., no multiple edges.)
            // adj.computeIfAbsent(v, k -> new ArrayList<>()).add(new int[]{u, wt});

        }

        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, src});
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int node = curr[1];

            if(d > dist[node]) continue;

            for(int[] edge : adj.getOrDefault(node, Collections.emptyList())){
                int adjNode = edge[0];
                int wt = edge[1];

                if(d+wt < dist[adjNode]){
                    dist[adjNode] = d+wt;
                    pq.offer(new int[]{d+wt, adjNode});
                }
            }
        }
        int maxDelay = 0;
        for(int i = 1; i<=n; i++){
            if(dist[i] == Integer.MAX_VALUE) return -1;
            maxDelay = Math.max(maxDelay, dist[i]);
        }
        return maxDelay;
    }
}
