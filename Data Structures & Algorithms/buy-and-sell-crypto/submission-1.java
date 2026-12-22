class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int profit = 0;
        int left = 0;

        // Calculate maximum profit
        for (int right = 1; right < prices.length; right++) {
          if(prices[right] > prices[left]) {
            profit = Math.max(profit, prices[right]-prices[left]);
          } else {
            left = right;
          }
        }

        return profit;
    }
}
