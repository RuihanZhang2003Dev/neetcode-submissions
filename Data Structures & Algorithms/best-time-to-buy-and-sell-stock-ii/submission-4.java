class Solution {
    public int maxProfit(int[] prices) {
        /*
        idea: 2 choices: 1 is to not do anything, so the profit is the same as the next day, or buy
        and sell the next day to see if it increases the profit
        */
        int len= prices.length;
        int[] maxProfit = new int[len];
        
        for (int i =len-2; i>= 0; i--) {
            int cool = maxProfit[i+1];
            int buy = prices[i+1] - prices[i] + maxProfit[i+1];
            maxProfit[i] = Math.max(cool, buy);
        }
        return maxProfit[0];
    }
}