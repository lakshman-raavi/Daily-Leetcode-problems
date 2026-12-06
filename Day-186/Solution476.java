class Solution {
    public int findComplement(int num) {
        StringBuilder sb=new StringBuilder();
        int t=num;
        while(t!=0){
            sb.append(String.valueOf(t%2));
            t/=2;
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='0'){
                res.append("1");
            }else{
                res.append("0");
            }
        }
        StringBuilder ans=res.reverse();
        return Integer.parseInt(ans.toString(), 2);
        
    }
}
