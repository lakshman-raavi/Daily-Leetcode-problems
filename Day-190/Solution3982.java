class Solution {
    public int fun2(int n){
        int cnt=0;
        int m1=Integer.MAX_VALUE;
        int m2=0;
        while(n!=0){
            m1=Math.min(m1,n%10);
            n/=10;
        }
        return m1;
    }
    public int fun(int n){
        int cnt=0;
        int m1=0;
        int m2=0;
        while(n!=0){
            m1=Math.max(m1,n%10);
            n/=10;
        }
        return m1;
    }
    public int maxDigitRange(int[] nums) {
        int n=nums.length;
        int maxrng=0;
        for(int i=0;i<n;i++){
            int m1=fun(nums[i]);
            int m2=fun2(nums[i]);
            maxrng=Math.max(maxrng,m1-m2);
        }
        int res=0;
        for(int i=0;i<n;i++){
            int m1=fun(nums[i]);
            int m2=fun2(nums[i]);
            int diff=m1-m2;
            if(diff==maxrng){
                res+=nums[i];
            }
        }
        return res;
    }
}
