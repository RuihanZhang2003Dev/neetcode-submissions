class Solution {
    public int searchInsert(int[] nums, int target) {
        // idea: binary search to find the position
        return helper(nums, target, 0, nums.length);
    }

    private int helper(int[] nums, int target, int left, int right) {
        if (left == right) return left;
        int mid = (left + right) /2;

        if (nums[mid] > target) return helper(nums, target, left, mid );
        else if (nums[mid] < target) return helper(nums, target, mid +1, right);
        
        return mid;
    }
}