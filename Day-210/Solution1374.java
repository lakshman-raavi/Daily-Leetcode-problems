class Solution {
    public String generateTheString(int n) {
        if(n%2==0){
            StringBuilder sb=new StringBuilder().repeat('a',n-1);
            sb.append('b');
            return sb.toString();
        }
        return new StringBuilder().repeat('a',n).toString();
    }
}
