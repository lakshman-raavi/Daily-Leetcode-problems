class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int max=-1;
        int[] dp=new int[n];
        int[] hash=new int[n];
        int last=-1;
        for(int i=0;i<n;i++){
            hash[i]=i;
            for(int prev=0;prev<i;prev++){
                if(nums[i]%nums[prev]==0 && 1+dp[prev]>dp[i]){
                    dp[i]=dp[prev]+1;
                    hash[i]=prev;
                }
            }
            if(dp[i]>max){
                max=dp[i];
                last=i;
            }
        }


        List<Integer> res=new ArrayList<>();
        res.add(nums[last]);

        while(hash[last]!=last){
            last=hash[last];
            res.add(nums[last]);
        }
        return res;
        
    }
}
