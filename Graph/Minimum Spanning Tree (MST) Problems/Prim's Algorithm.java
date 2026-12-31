// Time complexity - O(VE logE)
// Space complexity - O(V)

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n = adj.size();
        boolean[] inMST = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        pq.offer(new int[]{0, 0});
        int sum = 0;
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int node = curr[1];
            
            if(inMST[node]) continue;
            inMST[node] = true;
            sum += d;
            
            for(ArrayList<Integer> edge : adj.get(node)) {
                int adjNode = edge.get(0);
                int wt = edge.get(1);
                
                if(!inMST[adjNode]) {
                    pq.offer(new int[]{wt, adjNode});
                }
            }
        }
        return sum;
    }
}
