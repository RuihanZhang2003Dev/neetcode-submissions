class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        /*
        idea: 2 choices: keep the current one as cur max (reject all previous) or add include current 
        one into the cur max subarray. Do the same for curmin and have also a global min, the reason why
        we keep track of the global min is because global min provides a possible solution (total -
        global min might also be an answer) 
        */
        int curSum = 0;
        int maxSum = nums[0];
        int curMin = 0;
        int maxMin = nums[0];
        int total = 0;

        for (int n: nums) {
            total += n;
            curSum = Math.max(n, curSum + n);
            maxSum = Math.max(curSum, maxSum);
            curMin = Math.min(n, curMin + n);
            maxMin = Math.min(curMin, maxMin);
        }

        if (maxSum < 0) return maxSum;
        
        return Math.max(maxSum, total- maxMin);
    }
}