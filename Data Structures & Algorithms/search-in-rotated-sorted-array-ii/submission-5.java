class Solution {
    public boolean search(int[] nums, int target) {
       /*
       idea: same with rotated sorted array 1, just skip duplicates
       */ 
        int len = nums.length;
        int left = 0;
        int right = len -1;

        while (left <= right) {
            while (left + 1 <= right && nums[left] == nums[left + 1]) left++;
            while (right -1 >= left && nums[right] == nums[right -1]) right--;

            int mid = left + ((right - left)/2);
            if (nums[mid] == target) return true;

            /*
            if mid smaller than target, go right if the right is smaller than mid since it signals a drop
            and a number larger than mid might be there, or right is larger than target, meaning the 
            number is within the range of mid to right
            */
            if (nums[mid] < target) {
                if (nums[mid] > nums[right] || nums[right] >= target) left = mid+1;
                else right = mid -1;
            }
            /*
            if mid larger than target, go left if left is larger than mid, signaling that there is a drop
            and there might be a number smaller than mid. or if left is smaller than target, that means
            the target is within left range
            */
            else {
                if (nums[left] > nums[mid] || nums[left] <= target) right = mid -1;
                else left = mid +1;
            }
        }
        return false;
    }
}