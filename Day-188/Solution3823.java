class Solution {
    public String reverseByType(String s) {
        Deque<Character> st1=new ArrayDeque<>();
        Deque<Character> st2=new ArrayDeque<>();
        
        int n=s.length();
        for(int i=0;i<n;i++){
            
            char ch=s.charAt(i);
            if(Character.isLetter(ch))
            st1.push(ch);
            else
            st2.push(ch);
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch) && !st1.isEmpty())
            res.append(st1.pop());
            
            else if(!Character.isLetter(ch) && !st2.isEmpty())
            res.append(st2.pop());
            
        }
        return res.toString();
      
    }
}
