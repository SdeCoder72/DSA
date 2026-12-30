// BFS 
// Time complexity - O(V+E). // V = n
// Space complexity - O(V)
class Solution {
    private int[][] directions = {
        {-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}
    };
    private boolean isSafe(int r, int c, int[][] grid) {
        int n = grid.length;
        return c >= 0 && c < n && r >= 0 && r < n && grid[r][c] == 0;
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
        if(n == 1) return 1;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0, 1});

        while(!queue.isEmpty()) {
            int[] curr = queue.poll();
            int row = curr[0];
            int col = curr[1];
            int distance = curr[2];

            for(int[] dir : directions) {
                int nr = row + dir[0];
                int nc = col + dir[1];

                if(nr == n-1 && nc == n-1) {
                    return distance+1;
                }
                if(isSafe(nr, nc, grid)) {
                    queue.offer(new int[]{nr, nc, distance+1});
                    grid[nr][nc] = 1;
                }
            }
        }
        return -1;
    }
}
