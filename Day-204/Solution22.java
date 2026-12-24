class Solution {
    public void backtrack(int idx,char[] temp,int openc,int closec,int n,List<String> res){
        if(idx==n){
            res.add(String.valueOf(temp));
            return;
        }

        if(openc<n/2){
            temp[idx]='(';
            backtrack(idx+1,temp,openc+1,closec,n,res);
        }
        if(closec<openc){
            temp[idx]=')';
            backtrack(idx+1,temp,openc,closec+1,n,res);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        backtrack(0,new char[2*n],0,0,2*n,res);
        return res;
    }
}
