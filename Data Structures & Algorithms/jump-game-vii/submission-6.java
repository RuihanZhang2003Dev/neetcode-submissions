class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        /*
        idea: so 1 is like obstacles, we cannot land on 1s. so if the end is 1, then it is already
        unreachable. use bottom up dp, where index end is reachable, mark all reachable steps until the
        start

        better: use sliding window, count the number of reachable squares within that window, move the
        window at the same time as the index
        */

        int len = s.length();
        if (s.charAt(len -1) == '1') return false;
        boolean[] reachable = new boolean[len];

        reachable[len -1] = true;    // base case

        // check the first jump
        int reachableCount= 0;
        int curInd = len -2;
        while (curInd >= 0) {
            // move window to the left by 1
            if (curInd + minJump < len && reachable[curInd + minJump]) {
                reachableCount++;
            }
            if (curInd + maxJump+1 < len && reachable[curInd + maxJump +1] && reachableCount > 0) {
                reachableCount--;
            }
            char curC = s.charAt(curInd);
            if (curC == '1') {
                curInd--;
                continue;
            } 
            if (reachableCount > 0) reachable[curInd] = true;
            curInd--;
        }
        return reachableCount > 0;
    }
}