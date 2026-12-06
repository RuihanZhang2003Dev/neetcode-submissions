class Solution {
    public int[] productExceptSelf(int[] nums) {
        /*
        idea: get prefix and suffix of each number, the result is the prefix * suffix
        this solution requires 3 arrays: prefix and suffix and res, not good, so we use only res

        we put the prefix first in the res and then we put the suffix after into the same array, look
        at the ordering, we always put the previously updated prefix/suffix in the array first, then
        we update prefix and suffix
        */

        int len = nums.length;
        int[] res = new int[len];
        int pre = 1;
        for (int i= 0; i< len ; i++) {
            res[i] = pre;
            pre *= nums[i];
        }

        int suf = 1;
        for (int i = len -1; i >= 0; i--) {
            res[i] *= suf;
            suf *= nums[i];
        }

        return res;
    }
}  
