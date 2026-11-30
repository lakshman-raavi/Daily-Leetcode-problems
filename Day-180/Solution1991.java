class Solution {
    public int findMiddleIndex(int[] nums) {
        int n=nums.length;
        if(n==1)
        return 0;
        int[] pref=new int[n];
        
        pref[0]=nums[0];
        for(int i=1;i<n;i++){
            pref[i]=pref[i-1]+nums[i];
        }
        
        
        int[] suff=new int[n];
        
        suff[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            suff[i]=suff[i+1]+nums[i];
        }
        
        
        int res=-1;
        for(int i=0;i<n;i++)
        {
            if(i==0){
            if(suff[1]==0)
            return 0;
            continue;
            }
            
            if(i==n-1 ){
            if(pref[n-2]==0)
            return n-1;
            continue;
            }
            if(i+1<n && pref[i-1]==suff[i+1])
            return i;
        
        }
        
        return -1;
        
    }
}
