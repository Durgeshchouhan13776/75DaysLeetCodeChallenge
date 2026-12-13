
class Solution {
    public long maxProduct(int[] nums) {
        long max = Long.MIN_VALUE;
        long smax = Long.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            long val = Math.abs((long) nums[i]);

            if (val > max) {
                smax = max;
                max = val;
            }
            else if (val > smax) {
                smax = val;
            }
        }

        return max * smax * 100000L;
    }
}
