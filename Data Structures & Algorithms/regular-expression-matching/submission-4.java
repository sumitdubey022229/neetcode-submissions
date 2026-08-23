class Solution {
    Boolean[][] memo;
    public boolean isMatch(String s, String p) {
        memo = new Boolean[s.length()+1][p.length()+1];

        return isMatching(s, p, 0, 0);
    }

    public boolean isMatching(String s, String p, int i, int j) {
        if (p.length() == j)
            return i == s.length();

        if (memo[i][j] != null) {
            return memo[i][j];
        }
        boolean match = i < s.length() && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            return memo[i][j] =
                       ((match && isMatching(s, p, i + 1, j)) || isMatching(s, p, i, j + 2));
        }
        if (match) {
            return isMatching(s, p, i + 1, j + 1);
        }
        return false;
    }
}
