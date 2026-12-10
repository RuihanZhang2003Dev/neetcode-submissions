class Solution {
    public void sortColors(int[] nums) {
        /*
        idea: use 3 pointers, for 0 1 and 2
        use mid as pointer
        if 0, switch with mid, advance low and mid
        if 1, advance mid
        if 2, switch with high, advance high
        */
        int len = nums.length;
        int low = 0;
        int mid = 0;
        int hi = len-1;

        while (mid <= hi) {
            if (nums[mid] == 1) mid++;
            else if (nums[mid] == 0) {
                nums[mid] = nums[low];
                nums[low] = 0;
                low++;
                mid++;
            }
            else {
                nums[mid] = nums[hi];
                nums[hi] = 2;
                hi--;
            }
        }

    }
}