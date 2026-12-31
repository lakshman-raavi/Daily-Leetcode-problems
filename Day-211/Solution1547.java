class Solution {
    public int backtrack(int i, int j, int[] cuts, int[][] dp) {
        if (i > j) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int minc = Integer.MAX_VALUE;
        for (int idx = i; idx <= j; idx++) {
            int cost = cuts[j + 1] - cuts[i - 1] + backtrack(i, idx - 1, cuts, dp) + backtrack(idx + 1, j, cuts, dp);
            minc = Math.min(minc, cost);
        }
        return dp[i][j] = minc;
    }

    public int minCost(int n, int[] cut) {
        int[] cuts = new int[cut.length + 2];
        Arrays.sort(cut);
        cuts[0] = 0;
        for (int i = 0; i < cut.length; i++) {
            cuts[i + 1] = cut[i];
        }
        cuts[cut.length + 1] = n;

        int[][] dp = new int[cuts.length + 2][cuts.length + 2];
        for (int i = cut.length; i >= 1; i--) {
           
            for (int j = 1; j <= cut.length; j++) {
                if (i > j) {
                    continue;
                }
                int minc = Integer.MAX_VALUE;
                for (int idx = i; idx <= j; idx++) {
                    int cost = cuts[j + 1] - cuts[i - 1] + dp[i][idx - 1]
                            + dp[idx + 1][j];
                    minc = Math.min(minc, cost);
                }
                dp[i][j] = minc;
            }

        }
        return dp[1][cut.length];
    }
}
