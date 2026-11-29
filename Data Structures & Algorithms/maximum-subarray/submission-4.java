class Solution {
    public int maxSubArray(int[] nums) {
        /*
        idea: iterate through the array, keep track of the current sum and the max sum, if the current
        sum goes below 0, then restart count to 0 by rejecting all previous results, since they can
        only reduce the final result when included
        */

        int maxSum = Integer.MIN_VALUE;
        int curSum = 0;
        for (int n: nums) {
            curSum += n;
            maxSum = Math.max(curSum, maxSum);
            if (curSum < 0) curSum = 0;
        }
        return maxSum;
    }
}
