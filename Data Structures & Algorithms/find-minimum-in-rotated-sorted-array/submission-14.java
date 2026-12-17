class Solution {
    public int findMin(int[] nums) {
        /*
        idea: check for drop on the right, if there is a drop, then that means the min is on the right
        otherwise, it is on the left
        */
        int left = 0;
        int right = nums.length-1;

        while (left < right) {
            int mid = left + ((right - left)/2);
            if (nums[mid] > nums[right]) left = mid+1;
            else right = mid;
        }
        return nums[left];
    }
}
