class Solution {
    public int backtrack(int idx, int[] prices, int buy, int n, int[][][] dp, int cap) {
        if (cap == 0) {
            return 0;
        }
        if (idx == n) {
            return 0;
        }
        if (dp[idx][buy][cap] != -1) {
            return dp[idx][buy][cap];
        }
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(-prices[idx] + backtrack(idx + 1, prices, 0, n, dp, cap),
                    backtrack(idx + 1, prices, 1, n, dp, cap));
        } else {
            profit = Math.max(prices[idx] + backtrack(idx + 1, prices, 1, n, dp, cap - 1),
                    backtrack(idx + 1, prices, 0, n, dp, cap));
        }
        return dp[idx][buy][cap] = profit;
    }

    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][k+1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++)
                Arrays.fill(dp[i][j], -1);
        }
        return backtrack(0, prices, 1, n, dp, k);
    }
}
