class Solution {
    public int removeElement(int[] nums, int val) {
        /*
        idea: have a index that counts the number of element in the new array while keeping track of
        the number
        */
        int ind = 0;
        for (int n: nums) {
            if (n != val) {
                nums[ind] = n;
                ind++;
            }
        }
        return ind;
    }
}