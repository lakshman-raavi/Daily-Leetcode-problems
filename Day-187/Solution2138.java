class Solution {
    public String[] divideString(String s, int k, char fill) {
        int n=s.length();
        int rem=n%k;
        StringBuilder sb=new StringBuilder(s);
        while(rem!=0){
            sb.append((fill));
            rem=(rem+1)%k;
        }
        String[] res=new String[sb.length()/k];
        int m=0;
        for(int i=0;i<sb.length();i+=k){
            res[m]=sb.substring(i, i+k);
            m++;
        }
        return res;
    }
}
