class Solution {
    public int removeElement(int[] nums, int val) {
        /*
        idea: to remove in place, we are going to modify the part of the array we have already iterated 
        through
        */

        int ind = 0;
        int count = 0;
        for (int i= 0; i< nums.length; i++) {
            if (nums[i] != val) {
                nums[ind] = nums[i];
                ind++;
                count++;
            }
        }
        return count;
    }
}