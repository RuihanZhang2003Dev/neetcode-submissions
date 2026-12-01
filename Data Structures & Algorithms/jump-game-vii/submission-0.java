class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        /*
        idea: so 1 is like obstacles, we cannot land on 1s. so if the end is 1, then it is already
        unreachable. use bottom up dp, where index 0 is reachable, mark all reachable steps until the
        end
        */

        int len = s.length();
        if (s.charAt(len -1) == '1') return false;
        boolean[] reachable = new boolean[len];

        reachable[0] = true;    // base case

        int curInd = 0;
        while (curInd < len) {
            char curC = s.charAt(curInd);
            if (curC == '1' || !reachable[curInd]) {
                curInd++;
                continue;
            } 
            if (curInd + minJump < len) {
                for (int i = curInd + minJump; i<= Math.min(len-1, curInd+ maxJump); i++) {
                    // if current position is reachable and valid to check jumps, check jumps
                    // if the future one is reachable or the char is 1, continue, no need to recheck
                    if (!reachable[i] && s.charAt(i) == '0') reachable[i] = true;
                }
            }
            curInd++;
        }
        return reachable[len-1];
    }
}