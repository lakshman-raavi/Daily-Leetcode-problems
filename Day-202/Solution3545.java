class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        int[] temp=new int[map.size()];
        int m=0;
        for(Map.Entry<Character,Integer> e : map.entrySet()){
            temp[m]=e.getValue();
            m++;
        }
        Arrays.sort(temp);
        if(temp.length<=k){
            return 0;
        }
        int idx=0;
        int res=0;
        while((map.size()-idx)>k){
            res+=temp[idx];
            idx++; 
        }
        return res;
    }
}
