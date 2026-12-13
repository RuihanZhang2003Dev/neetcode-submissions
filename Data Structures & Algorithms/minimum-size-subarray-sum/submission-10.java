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
        int minSize = Integer.MAX_VALUE;
        while (right < len) {
            sum += nums[right];
            while (sum >= target) {
                minSize = Math.min(right - left +1, minSize);
                sum -= nums[left];
                left++;
            }  
            right++;
        }
        return  minSize == Integer.MAX_VALUE ? 0 : minSize;
    }
}