class Solution {

    public int backtrack(int idx, int[] prices, int buy, int n, int[][] dp,int fee) {
        if (idx == n) {
            return 0;
        }
        if (dp[idx][buy] != -1) {
            return dp[idx][buy];
        }
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(-prices[idx] + backtrack(idx + 1, prices, 0, n, dp,fee),
                    backtrack(idx + 1, prices, 1, n, dp,fee));
        } else {
            profit = Math.max(prices[idx]-fee + backtrack(idx + 1, prices, 1, n, dp,fee), backtrack(idx + 1, prices, 0, n, dp,fee));
        }
        return dp[idx][buy] = profit;
    }

    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return backtrack(0, prices, 1, n, dp,fee);
    }
}
