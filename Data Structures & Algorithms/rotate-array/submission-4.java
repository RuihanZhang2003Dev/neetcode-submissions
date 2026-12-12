class Solution {
    public void rotate(int[] nums, int k) {
        /*
        idea: reverse the string and then reverse the 2 parts with 1 from 0 to k and then the second 
        from k to end
        */
        int len = nums.length;
        int rotate = k % len;
        int left= 0;
        int right= len-1;
        reverse(nums, left, right);
        reverse(nums, left, rotate-1);
        reverse(nums, rotate, right);

    }

    // private function for reverse
    private void reverse(int[] nums, int l, int r) {
        while (l < r) {
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l++; r--;
        }
    }
}