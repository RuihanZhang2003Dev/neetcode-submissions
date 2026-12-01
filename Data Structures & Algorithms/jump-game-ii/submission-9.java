class Solution {
    public int jump(int[] nums) {
        /*
        idea: use range to record the furthest we can go from the current step, use a newright to update
        the furthest we can go for the next step
        */
        int left = 0;
        int right = 0;
        int step = 0;
        int len = nums.length;
        if (len == 1) return 0;

        while (right < len) {
            step++;
            int newRight = right+1;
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
