class Solution {
    public int maxAdjacentDistance(int[] nums) {
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(i==0){
                max=Math.max(max,Math.abs(nums[0]-nums[n-1]));
                
            }
            else {
                max=Math.max(max,Math.abs(nums[i-1]-nums[i]));
            }
        }
        return max;
    }
}
