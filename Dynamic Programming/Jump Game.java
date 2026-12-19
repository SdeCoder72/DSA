// Approach - 01 (Recursion memoization)
// Time complexity - O(n)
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

// Approach - 02 (Bottom up)
// Time complexity - O(n)
// Space complexity - O(n)

class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;

        boolean[] t = new boolean[n];
        t[0] = true;

        for(int i = 1; i<n; i++) {
            for(int j = i-1; j>= 0; j--){
                if(t[j] == true && j + nums[j] >= i) {
                    t[i] = true;
                    break;
                }
            }
        }
        return t[n-1];
    }
}

// Approach - 03 (optimal)
// Time complexity - O(n)
// Space complexity - O(1)
class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int maxReachable = 0;

        for(int i = 0; i<n; i++) {
            if(i > maxReachable) return false;
            maxReachable = Math.max(maxReachable, i+nums[i]);

        }
        return true;
        
    }
}
