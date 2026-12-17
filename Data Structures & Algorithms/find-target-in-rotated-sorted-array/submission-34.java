class Solution {
    public int search(int[] nums, int target) {
        /*
        idea: binary search, get mid, compare with target, if too large but the target is within the 
        drop, go right, if too small, go left if is part of drop, go right if the target is within right
        */

        int left = 0;
        int right = nums.length-1;

        while (left <= right) {
            int mid = left + ((right - left) /2);
            if (nums[mid] == target) return mid;

            // go right if: target is within drop, or mid is larger than right, signaling drop
            if (nums[mid] < target) {
                if (nums[mid] > nums[right] || nums[right] >= target) left = mid+1;
                else right = mid -1;
            }
            
            // go left if: mid is smaller than left, signaling there is a drop, or target is large than 
            // left, showing that target is withing this range
            else {
                if (nums[mid] < nums[left] || target >= nums[left]) right = mid -1;
                else left = mid +1;
            }
        }
        return -1;
    }
}
