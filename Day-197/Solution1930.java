class Solution {
    public int countPalindromicSubsequence(String s) {
        int n = s.length();
        int cnt = 0;
        int[] lastindex = new int[26];
        int[] firstindex = new int[26];
        Arrays.fill(firstindex, -1);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';
            if (firstindex[idx] == -1) {
                firstindex[idx] = i;
            }
            lastindex[idx] = i;
        }
        Set<String> res = new HashSet<>();
        for (int ii = 1; ii < n - 1; ii++) {
            for (int i = 0; i < 26; i++) {
                char ch = (char) ('a' + i); 
                int last = lastindex[i];
                int first = firstindex[i];

                if (first != -1 && first < ii && last > ii) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ch);
                    sb.append(s.charAt(ii));
                    sb.append(ch);
                    res.add(sb.toString());
                }

            }
        }

        return res.size();

    }
}
