class Solution {
    public int maxTurbulenceSize(int[] arr) {
        /*
        idea: keep track of prev and cur, if all of them fits, add cur to the mix, start by 
        including self. keep track of current subarray len and largest subarray len
        */

        int prev = arr[0];
        int curLen = 1;
        int maxLen = 1;
        boolean larger = true;
        boolean smaller = true;

        for (int i = 1; i< arr.length; i++) {
            int cur = arr[i];
            // only look at prev, but 
            if (cur == prev) curLen = 1;
            else {
                if (prev < cur && smaller) {
                    larger = true;
                    smaller = false;
                    curLen++;
                }
                else if (prev > cur && larger) {
                    larger = false;
                    smaller = true;
                    curLen++;
                }
                else curLen = 2;
            }
            maxLen = Math.max(curLen, maxLen);
            prev = cur;
        }
        return maxLen;
    }
}