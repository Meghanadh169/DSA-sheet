
class Solution {
    public int maxProfit(int[] prices) {

        int[][][] dp = new int[prices.length][2][3];

        for (int[][] row : dp) {
            for (int[] r : row) {
                Arrays.fill(r, -1);
            }
        }

        return findmaxprofit(0, 1, prices, 2, dp);
    }

    private static int findmaxprofit(
        int index, int flag, int[] prices,
        int cp, int[][][] dp) {

        if (cp == 0 || index == prices.length) return 0;

        if (dp[index][flag][cp] != -1)
            return dp[index][flag][cp];

        if (flag == 1) {
            int buy = -prices[index] +
                findmaxprofit(index + 1, 0, prices, cp, dp);

            int notbuy =
                findmaxprofit(index + 1, 1, prices, cp, dp);

            dp[index][flag][cp] = Math.max(buy, notbuy);
        }
        else {
            int sell = prices[index] +
                findmaxprofit(index + 1, 1, prices, cp - 1, dp);

            int notsell =
                findmaxprofit(index + 1, 0, prices, cp, dp);

            dp[index][flag][cp] = Math.max(sell, notsell);
        }

        return dp[index][flag][cp];
    }
}
