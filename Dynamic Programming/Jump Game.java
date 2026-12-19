// Approach - 01 (Recursion memoization)
// Time complexity - O(n^k)
// Space complexity - O(n)

class Solution {
    Boolean[] t;
    private boolean solve(int i, int[] nums, int n) {
        if(i == n-1) return true;

        if(t[i] != null) return t[i];
        
        for(int j = 1; j<=nums[i]; j++) {
            if(solve(i+j, nums, n) == true){
                return true;
            }
        }
        return t[i] = false;
    }
    public boolean canJump(int[] nums) {
        int n = nums.length;

        t = new Boolean[n];
        return solve(0, nums, n);
    }
}
