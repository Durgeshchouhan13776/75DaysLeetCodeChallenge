class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        long lsum = 0;
        long minDiff = Long.MAX_VALUE;
        int ansIndex = -1;
        
        for (int i = 0; i < n; i++) {
            lsum += nums[i];
            long rsum = totalSum - lsum;
            
            long leftAvg = lsum / (i + 1);
            long rightAvg = (n - i - 1 == 0) ? 0 : rsum / (n - i - 1);
            
            long diff = Math.abs(leftAvg - rightAvg);
            
            if (diff < minDiff) {
                minDiff = diff;
                ansIndex = i;
            }
        }
        
        return ansIndex;
    }
}