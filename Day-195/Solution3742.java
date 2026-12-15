class Solution {
    boolean is = false;

    public int backtrack(int i, int j, int[][] grid, int cost, int k, int[][][] dp) {
        if (i == 0 && j == 0) {
            is = true;
            return 0;
        }

        if (i < 0 || j < 0) {
            return Integer.MIN_VALUE;
        }

        // if (cost > k)
        //     return Integer.MIN_VALUE;

        if (dp[i][j][cost] != -1) {
            return dp[i][j][cost];
        }

        int up = Integer.MIN_VALUE;
        int left = Integer.MIN_VALUE;
        if (grid[i][j] >= 1 && cost + 1 <= k) {
            up = grid[i][j] + backtrack(i - 1, j, grid, cost + 1, k, dp);
        } else if (grid[i][j] == 0) {
            up = backtrack(i - 1, j, grid, cost, k, dp);
        }
        if (grid[i][j] >= 1 && cost + 1 <= k) {
            left = grid[i][j] + backtrack(i, j - 1, grid, cost + 1, k, dp);
        } else if (grid[i][j] == 0) {
            left = backtrack(i, j - 1, grid, cost, k, dp);
        }

        return dp[i][j][cost] = Math.max(up, left);

    }

    public int maxPathScore(int[][] grid, int k) {
        is = false;
        int n = grid.length;
        int m = grid[0].length;
        int[][][] dp = new int[n][m][k + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        int res = backtrack(n - 1, m - 1, grid, 0, k, dp);
        if (is == true)
            return res;

        return -1;
    }
}
