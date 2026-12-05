
class Solution {
    public int maxProfit(int k, int[] prices) {

        int n = prices.length;

        int[][][] dp = new int[n][2][k + 1];

        for (int[][] row : dp) {
            for (int[] r : row) {
                Arrays.fill(r, -1);
            }
        }

        return findmaxprofit(0, 1, k, prices, dp);
    }

    private static int findmaxprofit(
        int index, int flag, int cap,
        int[] prices, int[][][] dp) {

        if (cap == 0 || index == prices.length) {
            return 0;
        }

        if (dp[index][flag][cap] != -1) {
            return dp[index][flag][cap];
        }

        int profit;

        if (flag == 1) {

            // Buy
            int buy = -prices[index] +
                findmaxprofit(index + 1, 0, cap, prices, dp);

            // Skip buying
            int notBuy =
                findmaxprofit(index + 1, 1, cap, prices, dp);

            profit = Math.max(buy, notBuy);

        } else {

            // Sell: transaction completed
            int sell = prices[index] +
                findmaxprofit(index + 1, 1, cap - 1, prices, dp);

            // Skip selling
            int notSell =
                findmaxprofit(index + 1, 0, cap, prices, dp);

            profit = Math.max(sell, notSell);
        }

        return dp[index][flag][cap] = profit;
    }
}
