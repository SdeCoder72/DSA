// Approach - 01(Recursion memoization)
// Time complexity - O(n²)
// Space complexity - O(n²)

class Solution {
    int[][] t;
    private int solve(int i, int[] prices, int n, boolean isBuy) {
        if(i >= n) return 0;

        if(isBuy && t[i][1] != -1) {
            return t[i][1];
        }
        else if(!isBuy && t[i][0] != -1) {
            return t[i][0];
        }
        
        int profit = 0;
        if(isBuy) {
            
            int buy = solve(i+1, prices, n, false) - prices[i];
            int not_buy = solve(i+1, prices, n, true);
            profit = Math.max(profit, Math.max(buy, not_buy));
        }
        else {
            int sell = prices[i] + solve(i+2, prices, n, true);
            int not_sell = solve(i+1, prices, n, false);
            profit = Math.max(profit, Math.max(sell, not_sell));
        }

        if(isBuy) t[i][1] = profit;
        else t[i][0] = profit;

        return profit;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        boolean isBuy = true;

        t = new int[n][2];
        for(int[] row : t) {
            Arrays.fill(row, -1);
        }
        return solve(0, prices, n, isBuy);
    }
}

// Approach - 02(Bottom up)
// Time complexity - O(n²)
// Space complexity - O(n)

class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if(n == 0 || n == 1) return 0;
        
        int[] t = new int[n];
        t[0] = 0;
        t[1] = Math.max(0, prices[1] - prices[0]);

        for(int i = 2; i<n; i++) {
            t[i] = t[i-1];
            for(int j = 0; j<i; j++) {
                int prev_profit = j >= 2 ? t[j-2] : 0;
                int today_profit = prices[i] - prices[j];
                t[i] = Math.max(t[i], prev_profit + today_profit);
            }
        }
        return t[n-1];
    }
}
