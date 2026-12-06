class Solution {
    public int[] productExceptSelf(int[] nums) {
        /*
        idea: get prefix and suffix of each number, the result is the prefix * suffix
        */

        int len = nums.length;
        int[] suffixs = new int[len];
        Arrays.fill(suffixs, 1);
        int[] prefixs = new int[len];
        Arrays.fill(prefixs, 1);
        int pre = 1;
        for (int i= 0; i< len ; i++) {
            pre *= nums[i];
            prefixs[i] = pre;
        }

        int suf = 1;
        for (int i = len -1; i >= 0; i--) {
            suf *= nums[i];
            suffixs[i] = suf;
        }

        int[] res = new int[len];
        for (int i= 0; i< len; i++) {
            int n1 = 1;
            int n2 = 1;
            if (i - 1 >= 0)  n1 = prefixs[i-1];
            if (i + 1 < len) n2 = suffixs[i+1];
            res[i] = n1 * n2;
        }
        return res;
    }
}  
