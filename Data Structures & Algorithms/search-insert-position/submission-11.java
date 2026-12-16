class Solution {
    public int searchInsert(int[] nums, int target) {
        // idea: binary search to find the position
        int left = 0;
        int right = nums.length;

        while (left <= right) {
            if (left == right) return left;
            int mid = left + ((right - left)/2);

            if (nums[mid] > target) right = mid;
            else if (nums[mid] < target) left = mid+1;
            else return mid;
        }   
        return -1;
    }

    

}