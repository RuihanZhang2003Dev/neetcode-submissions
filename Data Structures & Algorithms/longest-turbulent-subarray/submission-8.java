class Solution {
    public int maxTurbulenceSize(int[] arr) {
        /*
        idea: keep track of prev and cur, if all of them fits, add cur to the mix, start by 
        including self. keep track of current subarray len and largest subarray len
        */

        int prev = arr[0];
        int curLen = 1;
        int maxLen = 1;
        int lastSign = 0; // -1 for smaller and 1 for larger

        for (int i = 1; i< arr.length; i++) {
            int cur = arr[i];
            // only look at prev
            if (cur == prev) {
                curLen = 1;
                lastSign = 0;
            }
            else {
                if (prev < cur) {
                    if (lastSign<= 0) curLen++;
                    else curLen = 2;
                    lastSign =1;
                }
                else if (prev > cur) {
                    if (lastSign >= 0) curLen++;
                    else curLen = 2;
                    lastSign = -1;
                }
                
            }
            maxLen = Math.max(curLen, maxLen);
            prev = cur;
        }
        return maxLen;
    }
}