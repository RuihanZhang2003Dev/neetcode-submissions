class Solution {
    public int maxProfit(int[] prices) {
        // idea: choose a single day to buy and another to sell, iterate through the array, check if
        // current price is min and if selling at current price generates a better profit

        int min = Integer.MAX_VALUE;
        int maxProf = 0;

        for (int p: prices) {
            min = Math.min(min, p);
            maxProf = Math.max(maxProf, p - min);
        }
        return maxProf;
    }
}
