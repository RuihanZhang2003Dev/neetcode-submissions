class Solution {
    public int[] productExceptSelf(int[] nums) {
        /*
        idea: use the result array, use prefix product and suffix product by iterating through the 
        array from front to back and then back to front
        */
        int len = nums.length;
        int[] res = new int[len];
        int pre = 1;
        for (int i = 0; i< len; i++) {
            res[i] = pre;
            pre *= nums[i];
        }
        int suf = 1;
        for (int i = len-1; i >= 0; i--) {
            res[i] *= suf;
            suf *= nums[i];
        }
        return res;
    }
}  
