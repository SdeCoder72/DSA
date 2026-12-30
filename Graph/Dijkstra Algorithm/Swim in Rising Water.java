// Time complexity - O(RC logRC)  R = rows, C = col
// Space complexity - O(RC)

class Solution {
    private int[][] directions = {{-1, 0}, {1, 0}, {0, -1},{0, 1}};
    private boolean isSafe(int r, int c, int n) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int[][] dist = new int[n][n];
        for(int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[0][0] = grid[0][0];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{grid[0][0], 0, 0});
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int time = curr[0];
            int row = curr[1];
            int col = curr[2];

            if(time > dist[row][col]) continue;

            if(row == n-1 && col == n-1) return dist[row][col];

            for(int[] dir : directions) {
                int nr = row + dir[0];
                int nc = col + dir[1];

                if(isSafe(nr, nc, n)) {
                    int maxTime = Math.max(grid[nr][nc], time);
                    if(maxTime < dist[nr][nc]){
                        dist[nr][nc] = maxTime;
                        pq.offer(new int[]{maxTime, nr, nc});
                    }
                }
            }
        }
        return 0;
    }
}
