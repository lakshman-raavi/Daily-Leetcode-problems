class Solution {
    public int fun(String s){
        int res=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int val=(int)(ch-'a');
            res=(res*10)+val;
        }
        return res;
    }
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        return fun(targetWord)==(fun(firstWord)+fun(secondWord));
    }
}
