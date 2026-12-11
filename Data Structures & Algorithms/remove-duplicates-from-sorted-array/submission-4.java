class Solution {
    public int removeDuplicates(int[] nums) {
        /*
        idea: have a pointer for the current element and the current position in the array with non
        duplicates.
        */
        int cur = nums[0];
        int ind = 1;
        for (int i = 0; i< nums.length; i++) {
            if (nums[i] != cur) {
                cur = nums[i];
                nums[ind] = cur;
                ind++;
            }
        }
        return ind;
    }
}