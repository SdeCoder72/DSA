// Time complexity - O(n)
// Space complexity - O(n)

class Solution {
    int[] t;
    private int solve(int n) {
        if(n == 0) return 0;
        if(t[n] != -1) return t[n];
        
        int minCount = Integer.MAX_VALUE;
        for(int i = 1; i*i <= n; i++) {
            int result = 1 + solve(n-i*i);
            minCount = Math.min(minCount, result);
        }
        return t[n] = minCount;
    }
    public int numSquares(int n) {
        t = new int[n+1];
        Arrays.fill(t, -1);
        return solve(n);
    }
}
