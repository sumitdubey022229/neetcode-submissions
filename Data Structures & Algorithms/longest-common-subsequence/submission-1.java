class Solution {
    int[][] memo;
    public int longestCommonSubsequence(String s1, String s2) {
        memo = new int[s1.length()][s2.length()];
        for (int[] i : memo) Arrays.fill(i, -1);
        return findLCS(s1, s2, 0, 0);
    }

    public int findLCS(String s1, String s2, int i1, int i2) {
        if (i1 == s1.length() || i2 == s2.length()) return 0;
        if (memo[i1][i2] != -1) return memo[i1][i2];

        if (s1.charAt(i1) == s2.charAt(i2)) {
            return memo[i1][i2] = 1 + findLCS(s1, s2, i1 + 1, i2 + 1);
        } else {
            return memo[i1][i2] = Math.max(findLCS(s1, s2, i1 + 1, i2), findLCS(s1, s2, i1, i2 + 1));
        }
    }
}
