class Solution {
    public int backtrack(int idx, int[] prices, int buy, int n, int[][] dp) {
        if (idx == n) {
            return 0;
        }
        if (dp[idx][buy] != -1) {
            return dp[idx][buy];
        }
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(-prices[idx] + backtrack(idx + 1, prices, 0, n, dp),
                    backtrack(idx + 1, prices, 1, n, dp));
        } else {
            profit = Math.max(prices[idx] + backtrack(idx + 1, prices, 1, n, dp), backtrack(idx + 1, prices, 0, n, dp));
        }
        return dp[idx][buy] = profit;
    }

    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] prev=new int[2];
        int[] curr=new int[2];
        curr[0]=0;
        prev[0]=0;
        for (int idx = n - 1; idx >= 0; idx--) {
            int profit=0;
            for (int buy = 0; buy <= 1; buy++) {
                
                if (buy == 1) {
                    profit = Math.max(-prices[idx] + prev[0],
                            prev[1]);
                } else {
                    profit = Math.max(prices[idx] + prev[1],
                            prev[0]);
                }
                curr[buy] = profit;
            }
            int[] temp=curr;
            curr=prev;
            prev=temp;

        }
        return prev[1];
    }
}
