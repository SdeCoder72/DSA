// Approach - 01 (Recursion memoization)
// Time complexity - O(n²)
// Space complexity - O(n²)

class Solution {
    int n;
    int[][] t;
    private int solve(int[][] nums, int row, int col) {
        if(row == n-1) return nums[row][col];

        if(t[row][col] != Integer.MIN_VALUE) {
            return t[row][col];
        }
        
        int sum = nums[row][col];
        int minSum = Integer.MAX_VALUE;
        if(row+1 < n && col-1 >= 0)
            minSum = Math.min(minSum, sum + solve(nums, row+1, col-1));
        if(row+1 < n)
            minSum = Math.min(minSum, sum + solve(nums, row+1, col));
        if(row+1 < n && col+1 < n)
            minSum = Math.min(minSum, sum + solve(nums, row+1, col+1));
    
        return t[row][col] = minSum;
    }
    public int minFallingPathSum(int[][] nums) {
        n = nums.length;
        t = new int[n][n];
        for(int[] row : t) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        int result = Integer.MAX_VALUE;
        int row = 0;
        for(int col = 0; col < n; col++) {
            result = Math.min(result, solve(nums, row, col));
        }
        return result;
    }
}

// Approach - 02 (Bottom up)
// Time complexity - O(n²)
// Space complexity - O(n²)

class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] t = new int[n][n];

        // fill the first row
        for(int col = 0; col < n; col++) {
            t[0][col] = matrix[0][col];
        }

        // fill the grid
        for(int row = 1; row < n; row++) {
            for(int col = 0; col<n; col++) {
                int a = Integer.MAX_VALUE;   // col-1 >= 0
                int b = t[row-1][col];
                int c = Integer.MAX_VALUE;   // col+1 < n

                if(col-1 >= 0) a = t[row-1][col-1];
                if(col+1 < n) c = t[row-1][col+1];

                t[row][col] = matrix[row][col] + Math.min(a, Math.min(b, c));
            }
        }

        // find min from last row
        int lastRow = n-1;
        int result = Integer.MAX_VALUE;
        for(int col = 0; col<n; col++) {
            result = Math.min(result, t[lastRow][col]);
        }
        return result;
    }
}
