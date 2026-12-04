class Solution {
    public void sortColors(int[] nums) {
        /*
        idea: have 3 pointers, 1 for 0, 1 for 1s and 1 for 2s
        */
        int low = 0;
        int hi = nums.length-1;
        int mid = 0;
           
        while (mid <= hi) {
            if (nums[mid] == 1) mid++;
            else if (nums[mid] == 0) {                    
                nums[mid]= nums[low];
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