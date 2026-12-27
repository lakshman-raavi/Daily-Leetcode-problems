class Solution {
    public long findPermutationDifference(String s, String t) {
        long res=0;
        Map<Character,List<Integer>> map1=new HashMap<>();
        Map<Character,List<Integer>> map2=new HashMap<>();
        Map<Character,Integer> ptr=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!map1.containsKey(ch)){
                map1.put(ch,new ArrayList<>());
            }
            map1.get(ch).add(i);
        }

        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(!map2.containsKey(ch)){
                map2.put(ch,new ArrayList<>());
            }
            map2.get(ch).add(i);
        }

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int p=ptr.getOrDefault(ch,0);
            int firstidx=map2.get(ch).get(p);
            res+=(long)Math.abs(i-firstidx);
            ptr.put(ch,p+1);
        }

        return res;
    }
}
