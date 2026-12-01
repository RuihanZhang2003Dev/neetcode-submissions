class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        /*
        idea: so 1 is like obstacles, we cannot land on 1s. so if the end is 1, then it is already
        unreachable. use bottom up dp, where index end is reachable, mark all reachable steps until the
        start
        */

        int len = s.length();
        if (s.charAt(len -1) == '1') return false;
        boolean[] reachable = new boolean[len];

        reachable[len -1] = true;    // base case

        int curInd = len -2;
        while (curInd >= 0) {
            char curC = s.charAt(curInd);
            if (curC == '1') {
                curInd--;
                continue;
            } 
            if (curInd + minJump < len) {
                for (int i = curInd + minJump; i<= Math.min(len-1, curInd+ maxJump); i++) {
                    // if current position is reachable and valid to check jumps, check jumps
                    // if the future one is reachable or the char is 1, continue, no need to recheck
                    if (reachable[i]) {
                        reachable[curInd] = true;
                        break;
                    }
                }
            }
            curInd--;
        }
        return reachable[0];
    }
}