class Solution {
    public int absDifference(int[] nums, int k) {
        int diff1=0;
        int diff2=0;
        int n=nums.length;
        Arrays.sort(nums);
        int t=k;
        int right=n-1;
        int left=0;
        while(right>=0 && k!=0){
            diff1+=nums[right];
            right--;
            k--;
        }
        
        while(left<n && t!=0){
            diff2+=nums[left];
            left++;
            t--;
        }
        return diff1-diff2;
        
    }
}
