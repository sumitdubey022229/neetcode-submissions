class Solution {
    Boolean[][] memo;

    public boolean isInterleave(String s1, String s2, String s3) {
        memo = new Boolean[s1.length() + 1][s2.length() + 1];
        if (s1.length() + s2.length() != s3.length())
            return false;
        return isInterleaveHelper(s1, s2, s3, 0, 0);
    }

    public boolean isInterleaveHelper(String s1, String s2, String s3, int i, int j) {
        if (i == s1.length() && j == s2.length() && i + j == s3.length()) {
            return true;
        }
        if (i + j > s3.length())
            return false;
        if (memo[i][j] != null)
            return memo[i][j];

        boolean sol = false;
        if (s1.length() > i && s1.charAt(i) == s3.charAt(i + j)) {
            sol = isInterleaveHelper(s1, s2, s3, i + 1, j);
        }
        boolean sol2 = false;
        if (s2.length() > j && s2.charAt(j) == s3.charAt(i + j)) {
            sol2 = isInterleaveHelper(s1, s2, s3, i, j + 1);
        }
        return memo[i][j] = sol || sol2;
    }

}