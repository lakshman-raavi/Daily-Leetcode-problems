class Solution {
    public String greatestLetter(String s) {
        int n = s.length();
int res = 0;

for (int i = 0; i < n; i++) {
    char ch = s.charAt(i);

    if (Character.isLowerCase(ch)) {
        char ch1 = (char)(ch - 32);

        if (s.indexOf(ch1) != -1) {
            res = Math.max(res, (int) ch1);
        }
    }
}

if (res != 0)
    return String.valueOf((char) res);

return "";
    }
}
