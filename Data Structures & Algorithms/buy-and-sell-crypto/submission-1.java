class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit = 0;
        int currentMin = prices[0];

        for(int i = 1 ; i < prices.length ; i++)
        {
            maxProfit = Math.max(maxProfit, prices[i]-currentMin);
            currentMin = Math.min(currentMin, prices[i]);
        }

        return maxProfit;
        
    }
}
