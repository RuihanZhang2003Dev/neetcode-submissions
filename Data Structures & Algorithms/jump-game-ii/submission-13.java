class Solution {
    public int jump(int[] nums) {
        /*
        idea: use range to record the furthest we can go from the current step, if we can reach the end 
        within current range, then return the step
        */
        int left = 0;
        int right = 0;
        int step = 0;
        int len = nums.length;
        if (len == 1) return 0;

        while (right < len) {
            step++;
            int newRight = right;
            while (left <= right) {
                if (left + nums[left] >= newRight) newRight = left + nums[left];
                if (newRight >= len-1) return step;
                left++;
            }
            right = newRight;
        }
        return step;
    }
}
