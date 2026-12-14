class Solution {
    public String longestPalindrome(String s) {
        String str = "";
        for (int l = 0; l < s.length(); l++) {
            for (int r = l; r < s.length(); r++) {
                if (s.charAt(l) == s.charAt(r)) {
                    int ln = l;
                    int rn = r;
                    while (ln < rn) {
                        if (s.charAt(ln) != s.charAt(rn)) {
                            break;
                        }
                        ln++;
                        rn--;
                    }
                    if (ln >= rn && str.length() < (r - l + 1)) {
                        str = "";
                        for (int i = l; i <= r; i++) {
                            str += s.charAt(i);
                        }
                    }

                }
            }
        }

        return str;
    }
}