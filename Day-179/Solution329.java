class Solution {
    public int backtrack(int i, int j, int[][] grid,int n, int m,int[][] dp) {
        if (i < 0 || i >= n || j >= m || j < 0) {
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int right = 0;
        int down = 0;
        int up = 0;
        int left = 0;
        if (j + 1 < m && grid[i][j + 1] > grid[i][j]) {
            right = 1 + backtrack(i, j + 1, grid, n, m,dp);
        }

        if (i + 1 < n &&
                grid[i + 1][j] > grid[i][j]) {
            down = 1 + backtrack(i + 1, j, grid, n, m,dp);
        }

        if (i - 1 >= 0 && 
                grid[i - 1][j] > grid[i][j]) {
            up = 1 + backtrack(i - 1, j, grid, n, m,dp);
        }

        if (j - 1 >= 0 && grid[i][j - 1] > grid[i][j]) {
            left = 1 + backtrack(i, j - 1, grid, n, m,dp);
        }
        return dp[i][j]= Math.max(left, Math.max(right, Math.max(up, down)));
    }

    public int longestIncreasingPath(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int max = 0;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                max = Math.max(max, backtrack(i, j, matrix, n, m,dp));
            }
        }

        return max+1;
    }
}
