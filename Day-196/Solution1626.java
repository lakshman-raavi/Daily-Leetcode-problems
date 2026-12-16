class Solution {
    public int backtrack(int idx, int[][] arr, int prev, int n,int[][] dp) {
        if (idx == n) {
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int notake = 0 + backtrack(idx + 1, arr, prev, n,dp);
        int take = 0;
        if (prev == -1 || arr[prev][1] >= arr[idx][1]) {
            take = arr[idx][1] + backtrack(idx + 1, arr, idx, n,dp);
        }
        return dp[idx][prev+1]=Math.max(take, notake);
    }

    public int bestTeamScore(int[] scores, int[] ages) {
        int n = scores.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = ages[i];
            arr[i][1] = scores[i];
        }
        Arrays.sort(arr, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(b[0], a[0]);
        });
        int[][] dp=new int[n][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return backtrack(0, arr, -1, n,dp);
    }
}
