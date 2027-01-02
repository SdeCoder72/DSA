// Time complexity - O(n)
// Space complexity - O(1)

class Solution {
    public int secondHighest(String s) {
        int firstLargest = -1;
        int secondLargest = -1;
        for(char ch : s.toCharArray()) {
            int num = ch - '0';
            if(num > 9) continue;
            else if(num > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = num;
            }
            else if(num > secondLargest && num < firstLargest) {
                secondLargest = num;
            }
        }
        return secondLargest;
    }
}
