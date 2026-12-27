class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {


        int res=x;
        int takenTime=0;
        while(res<70 && res+1<=100 && takenTime+fastRate<=t){
            res++;
            takenTime+=fastRate;
        }

        while(res+1<=100 && takenTime+slowRate<=t){
            res++;
            takenTime+=slowRate;
        }

        return res;
    }
}
