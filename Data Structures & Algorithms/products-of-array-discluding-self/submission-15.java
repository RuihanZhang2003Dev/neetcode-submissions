class Solution {
    public int[] productExceptSelf(int[] nums) {
        /*
        idea: get prefix and suffix of each number, the result is the prefix * suffix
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
