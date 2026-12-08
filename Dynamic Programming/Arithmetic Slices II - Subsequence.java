// Time complexity - O(n²)
// Space complexity - O(n²)

class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        Map<Long, Integer>[] arrOfMap = new HashMap[n];
        int result = 0;

        for(int i = 0; i<n; i++) {
            arrOfMap[i] = new HashMap<>();
            for(int j = 0; j<i; j++) {
                long diff = (long) nums[i] - nums[j];
                int freq_j = arrOfMap[j].getOrDefault(diff, 0);

                result += freq_j;
                arrOfMap[i].put(diff, arrOfMap[i].getOrDefault(diff, 0) + freq_j + 1);
            }
        }
        return result;
    }
}
