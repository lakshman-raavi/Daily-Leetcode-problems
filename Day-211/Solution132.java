class Solution {
    public int backtrack(int idx,String s,int[] dp){
        if(idx==s.length()){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int min=Integer.MAX_VALUE;
        for(int i=idx;i<s.length();i++){
            if(isPalindrome(s.substring(idx,i+1))==true){
                int cost=1+backtrack(i+1,s,dp);
                min=Math.min(min,cost);
            }
        }
        return dp[idx]=min;
    }
    public boolean isPalindrome(String s){
        int l=0;
        int h=s.length()-1;
        while(l<=h){
            if(s.charAt(l)!=s.charAt(h)){
                return false;
            }
            l++;
            h--;
        }
        return true;
    }
    public int minCut(String s) {
        int n=s.length();
        
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return backtrack(0,s,dp)-1;
        
    }
}
