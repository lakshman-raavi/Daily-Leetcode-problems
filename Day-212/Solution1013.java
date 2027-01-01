class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int n=arr.length;
        int sum=0;
        for(int i=0;i<n-2;i++){
            sum+=arr[i];
            int sum1=0;
            int j=i+1;
            boolean isj=false;
            boolean isk=false;
            for(j=i+1;j<n-1;j++){
                sum1+=arr[j];
                if(sum1==sum){
                    isj=true;
                    break;
                }
            }
            int sum2=0;
            if(isj==true){
               
                for(int k=j+1;k<n;k++){
                    sum2+=arr[k];
                }
            }

            if(isj==true && sum2==sum){
                return true;
            }
        }
        return false;
    }
}
