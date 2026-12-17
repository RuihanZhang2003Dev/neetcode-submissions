class Solution {
    public int search(int[] nums, int target) {
        /*
        idea: binary search, compare left and right, beware of the drops
        */

        int left = 0;
        int right = nums.length-1;

        while (left <= right) {
            int mid = left + ((right - left)/2);
            if (nums[mid] == target) return mid;
            
            // if target larger than mid: go right if there is a drop, since it means elements larger 
            // than mid is there, or if right is larger or equal to mid, meaning target is within right
            // and mid 
            if (target > nums[mid]) {
                if (nums[right] < nums[mid] || nums[right] >= target) left = mid +1;
                else right = mid -1;
            }
            /*
            idea: if the target is smaller than mid: go left if left is smaller or equal to target, 
            or left is larger than mid, meaning the drop is in the left side, and garanteed to have 
            smaller nums
            */
            else {
                if (nums[mid] < nums[left] || nums[left] <= target) right = mid -1;
                else left = mid+1;
            }
        }
        return -1;
    }
}
