class Solution {
    public int majorityElement(int[] nums) {
        /*
        idea: keep count of the current element, if the current element in the array is not equal to
        the candidate elements, then decrease count, return the survived element
        */
        int count = 0;
        int can = nums[0];

        for (int n : nums) {
            if (can != n) {
                count--;
                if (count < 0) can = n;
            }
            else count++;
        }
        return can;
    }
}