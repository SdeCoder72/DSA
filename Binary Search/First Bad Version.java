// Time complexity - O(log n * c)
// Space complexity - O(1)

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    private int solve(int l, int r){
        int result = 1;
        while(l <= r) {
            int mid = l + (r-l)/2;
            if(isBadVersion(mid)){
                result = mid;
                r = mid-1;
            }
            else {
                l = mid+1;
            }
        }
        return result;
    }
    public int firstBadVersion(int n) {
        return solve(0, n);
    }
}
