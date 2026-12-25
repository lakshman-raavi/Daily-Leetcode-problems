class Solution {
    public int backtrack(int i, int j, int[][] grid, int stepCount, int validCount, int n, int m) {
        if (i >= n || j >= m || i < 0 || j < 0 || grid[i][j] == -1) {
            return 0;
        }
        if (grid[i][j] == 2) {
            if (stepCount !=0 && validCount!=0 && stepCount == validCount)
                return 1;
            return 0;
        }
        int visited = grid[i][j];
        grid[i][j] = -1;

        int up = 0;
        int left = 0;
        int right = 0;
        int down = 0;
        if (i - 1 >= 0 && grid[i - 1][j] != -1) {
            up = backtrack(i - 1, j, grid, stepCount + 1, validCount, n, m);
        }
        if (j - 1 >= 0 && grid[i][j - 1] != -1) {
            left = backtrack(i, j - 1, grid, stepCount + 1, validCount, n, m);
        }
        if (j + 1 < m && grid[i][j + 1] != -1) {
            right = backtrack(i, j + 1, grid, stepCount + 1, validCount, n, m);
        }
        if (i + 1 < n && grid[i + 1][j] != -1) {
            down = backtrack(i + 1, j, grid, stepCount + 1, validCount, n, m);
        }

        grid[i][j] = visited;
        return up + left + right + down;

    }

    public int uniquePathsIII(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int validCount = 0;
        int startRow = 0, startCol = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    validCount++;
                } else if (grid[i][j] == 1) {
                    startRow = i;
                    startCol = j;
                    validCount++; 
                }
            }
        }
        return backtrack(startRow,startCol ,grid, 0, validCount, n, m);
    }
}
