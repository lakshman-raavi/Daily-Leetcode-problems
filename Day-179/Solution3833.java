class Solution {
    public int dominantIndices(int[] nums) {
        int n=nums.length;
        int count=0;
        for(int i=0;i<n-1;i++){
            int sum=0;
            int j;
            int res=0;
            for(j=i+1;j<n;j++){
                sum+=nums[j];
                res++;
            }
            
            if(res>0 && nums[i]>(int)Math.ceil(sum/res)){
                count++;
            }
        }
        return count;
    }
}
