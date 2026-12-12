class Solution {
    public String capitalizeTitle(String title) {
        String[] word = title.split(" ");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < word.length; i++) {
            StringBuilder res = new StringBuilder(word[i].toLowerCase());

            if (res.length() > 2) {
                res.setCharAt(0, Character.toUpperCase(res.charAt(0)));
            }

            sb.append(res);

            if (i != word.length - 1)
                sb.append(" ");
        }

        return sb.toString();
    }
}
