class Solution {
    int[][] memo;
    public boolean wordBreak(String s, List<String> wordDict) {

        HashSet<String> set = new HashSet<>(wordDict);

        memo = new int[s.length()+1][s.length()+1];
        for (int[] m : memo) Arrays.fill(m, -1);
        return breakTheWord(s, set, 0, 1);
    }

    public boolean breakTheWord(String s, HashSet<String> wordDict, int start, int end) {
        if (start > end || end > s.length())
            return false;

        if (memo[start][end] != -1)
            return memo[start][end] == 0 ? false : true;

        String sub = s.substring(start, end);
        if (wordDict.contains(sub)) {
            if (end == s.length()) {
                memo[start][end] = 1;
                return true;
            }

            memo[start][end] = (breakTheWord(s, wordDict, end, end + 1)
                                   || breakTheWord(s, wordDict, start, end + 1))
                ? 1
                : 0;
        } else {
            memo[start][end] = breakTheWord(s, wordDict, start, end + 1) ? 1 : 0;
        }
        return memo[start][end] == 1 ? true : false;
    }
}
