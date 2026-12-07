class Solution {
    public int maxProfit(int[] prices) {
        /*
        idea: use bottom up dp to get the maximum profit, go from back to front, 2 options: buy or 
        not buy, if you buy, then check if buying helps the maxprofit of next day, and not buying, 
        which means do nothing
        */

        int len = prices.length;
        int[] maxProfit = new int[len];

        for (int i = len -2; i >= 0; i--) {
            int buy = prices[i+1] - prices[i] + maxProfit[i+1];
            int cool = maxProfit[i+1];
            maxProfit[i] = Math.max(buy, cool);
        }
        return maxProfit[0];
    }
}