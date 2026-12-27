// Time complexity - O((V+E) log V)
// Space complexity - O(V)

class Solution {
    private int[][] directions = {
        {-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}
    };
    private boolean isSafe(int r, int c, int[][] grid) {
        int n = grid.length;
        return r >= 0 && r < n && c >= 0 && c < n && grid[r][c] == 0;
    }

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
        if(n == 1) return 1;

        int[][] dist = new int[n][n];
        for(int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 1;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{1, 0, 0});
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int row = curr[1];
            int col = curr[2];

            if(d > dist[row][col]) continue;

            if(row == n-1 && col == n-1) {
                return d;
            }

            for(int[] dir : directions) {
                int nr = row + dir[0];
                int nc = col + dir[1];

                if(isSafe(nr, nc, grid) && d+1 < dist[nr][nc]){
                    dist[nr][nc] = d + 1;
                    pq.offer(new int[]{d+1, nr, nc});
                    grid[nr][nc] = 1;
                }
            }
        }
        return -1;
        
    }
}
