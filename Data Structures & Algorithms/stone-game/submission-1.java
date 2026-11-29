class Solution {
    public boolean stoneGame(int[] piles) {
        /*
        idea: bottom up dp, 2 choices for player: either choose left or right. we only care about 
        alice's stone amount, hence if now it is bob's round, we set it at 0 (we decide who's round
        is it by the length of subarray limited by l and r %2, since alice always starts first, alice
        will make the move when r-l is even)
        */
        int n = piles.length;
        int[][] dp = new int[n][n];

        for (int l = n-1; l>= 0; l--) {
            for (int r = l; r < n ; r++) {
                boolean even = (r - l) %2 == 0;

                int left = 0;
                int right = 0;
                if (even) {
                    left = piles[l];
                    right = piles[r];
                }

                if (l == r) {
                    dp[l][r] = left;
                }
                else {
                    // when pointing at 2 different positions: either choose left and advance left (
                    // take what was stored in the left + 1 position) or choose right and shrink from
                    // right (take what was previously stored in the right -1 position)
                    dp[l][r] = Math.max(dp[l +1][r] + left, dp[l][r-1] + right);
                }
            }
        }
        int total= 0;
        for (int pile: piles) {
            total += pile;
        }
        int aliceScore = dp[0][n-1];    // alice's score is the best result from 0 to the end of pile
        return aliceScore > total - aliceScore;
    }
}