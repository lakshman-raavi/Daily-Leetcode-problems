class Solution {
    public boolean validDigit(int n, int x) {
       String str=new String(String.valueOf(n));
       if(!str.contains(String.valueOf(x)))
       return false;
       int idx=str.indexOf(String.valueOf(x));
       return idx!=0;
    }
}
