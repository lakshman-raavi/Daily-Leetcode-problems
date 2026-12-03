class Solution {
    public int countMonobit(int n) {
        int res = 0;

        for(int i = 0; i <= n; i++) {
            int c1 = 0;
            int c2 = 0;

            if(i == 0) {
                res++;
                continue;
            }

            for(int j = 0; j < 31; j++) {
                if((i & (1 << j)) != 0)
                    c1++;
                else if((i >> j) > 0)
                    c2++;
            }

            if(c1 == 0 || c2 == 0)
                res++;
        }

        return res;
    }
}
