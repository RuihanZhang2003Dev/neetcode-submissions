class Solution {
    public int findDuplicate(int[] nums) {
        /*
        idea: considering that the nums is of range 1 to n, we can use nums as index, and mark the 
        visited num on the visited index as negative. so that next time we visit the same index, we know
        the duplicated nums
        */

        for (int i = 0; i< nums.length; i++) {
            int ind = Math.abs(nums[i]) -1;
            if (nums[ind] < 0) return ind +1;
            nums[ind] *= -1;
        }
        return 0;
    }
}
