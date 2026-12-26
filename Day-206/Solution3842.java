class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        int[] temp=new int[101];
        for(int i=0;i<bulbs.size();i++){
            temp[bulbs.get(i)]++;
        }

        for(int i=1;i<=100;i++){
            if(temp[i]%2!=0){
                res.add(i);
            }
        }
        
        return res;
    }
}
