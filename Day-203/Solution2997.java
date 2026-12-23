class Solution {
    public int minOperations(int[] nums, int k) {
        int cnt=0;
        int n=nums.length;
        int ans=0;
        for(int i=0;i<n;i++){
            ans^=nums[i];
        }
        ans=ans^k;
        for(int i=0;i<31;i++){
            if((ans&(1<<i))!=0){
                cnt++;
            }
        }
        return cnt;

        
    }
}
