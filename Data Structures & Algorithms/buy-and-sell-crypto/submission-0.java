class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int profit = 0;
        int[] lMax = new int[prices.length];

        lMax[prices.length - 1] = prices[prices.length - 1];

        // Find maximum price from right to left
        for (int i = prices.length - 2; i >= 0; i--) {
            lMax[i] = Math.max(lMax[i + 1], prices[i]);
        }

        // Calculate maximum profit
        for (int i = 0; i < prices.length - 1; i++) {
            profit = Math.max(profit, lMax[i] - prices[i]);
        }

        return profit;
    }
}
