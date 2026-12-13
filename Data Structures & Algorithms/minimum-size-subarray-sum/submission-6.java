class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        /*
        idea: same as the longest substring without repeating characters but now with numbers and a 
        target
        */

        int sum = 0;
        int left =0;
        int right = 0;
        int len = nums.length;
        int minSize = 0;
        while (right < len) {
            sum += nums[right];
            while (sum >= target) {
                minSize = minSize == 0 ? right - left +1 : Math.min(right - left +1, minSize);
                sum -= nums[left];
                left++;
            }  
            right++;
        }
        return minSize;
    }
}