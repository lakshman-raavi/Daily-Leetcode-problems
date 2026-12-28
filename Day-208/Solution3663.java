class Solution {
    public int getLeastFrequentDigit(int n) {
        int[] freq=new int[11];
        
        while(n!=0){
            freq[n%10]++;
            n/=10;
        }
        int min=Integer.MAX_VALUE;
        int res=0;
        for(int i=0;i<=9;i++){
            if(freq[i]!=0 && freq[i]<min){
                min=freq[i];
                res=i;
            }
        }
        return res;

    }
}
