// Time complexity - O(n * nlogn)
// Space complexity - O(n)

class Solution {
    int[] t;
    private int getNextIndex(int[][] jobs, int l, int r, int jobEnd) {
        int result = r+1; // n = r+1
        
        while(l <= r) {
            int mid = l + (r-l)/2;
            if(jobs[mid][0] >= jobEnd){
                result = mid;
                r = mid-1;
            } else {
                l = mid+1;
            }
        }
        return result;
    }
    private int solve(int i, int[][] jobs, int n){
        if(i >= n) return 0;
        
        if(t[i] != -1) return t[i];
        
        int nextIndex = getNextIndex(jobs, i+1, n-1, jobs[i][1]);
        int take = jobs[i][2] + solve(nextIndex, jobs, n);
        int skip = solve(i+1, jobs, n);

        return t[i] = Math.max(take, skip);
    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][3];

        for(int i = 0; i<n; i++) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }

        Arrays.sort(jobs, Comparator.comparingInt(a -> a[0]));
        t = new int[n];
        Arrays.fill(t, -1);
        return solve(0, jobs, n);
    }
}
