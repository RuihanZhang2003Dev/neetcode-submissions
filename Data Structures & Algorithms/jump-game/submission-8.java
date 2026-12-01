class Solution {
    public boolean canJump(int[] nums) {
        /*
        idea: use bottom up dp, record the latest step that can reach the end, if the current step can
        reach the latest step that reaches the end, then that means the current step can also reach
        the end
        */
        int len = nums.length;
        if (len <= 1) return true;
        int canReach = len-1;
        for (int i = len -2; i>= 0; i--) {
            if (i + nums[i] >= canReach) canReach = i;
        }
        return canReach == 0;
    }
}
