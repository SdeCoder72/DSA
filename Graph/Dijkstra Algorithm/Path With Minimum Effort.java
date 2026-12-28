// Time complexity - O((V+E) logV)
// Space complexity - O(V+E)

class Solution {
    private int[][] directions = {{-1, 0}, {1, 0}, {0, -1},{0, 1}};
    private boolean isSafe(int r, int c, int m, int n){
        return r >= 0 && r < m && c >= 0 && c < n;
    }
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        if(m == 1 && n == 1) return 0;
        
        int[][] dist = new int[m][n];
        for(int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[0][0] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[] {0, 0, 0});

        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int effort = curr[0];
            int row = curr[1];
            int col = curr[2];
            int d = heights[row][col];

            if(effort > dist[row][col]) continue;

            for(int[] dir : directions) {
                int nr = row + dir[0];
                int nc = col + dir[1];

                if(isSafe(nr, nc, m, n)) {
                    int adjD = heights[nr][nc];
                    int maxEffort = Math.max(effort, Math.abs(adjD - d));

                    if(maxEffort < dist[nr][nc]) {
                        dist[nr][nc] = maxEffort;
                        pq.offer(new int[]{maxEffort, nr, nc});
                    }
                }
            }
        }
        return dist[m-1][n-1];
    }
}
