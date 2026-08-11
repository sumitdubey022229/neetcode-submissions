public class Solution {
    Boolean[][] memo;

    public boolean checkValidString(String s) {
        memo = new Boolean[s.length()][s.length()];
        return dfs(0, 0, s);
    }

    private boolean dfs(int i, int open, String s) {
        if (open < 0)
            return false;
        if (i == s.length())
            return open == 0;

        if (memo[i][open] != null)
            return memo[i][open];

        if (s.charAt(i) == '(') {
            memo[i][open] = dfs(i + 1, open + 1, s);
        } else if (s.charAt(i) == ')') {
            memo[i][open] = dfs(i + 1, open - 1, s);
        } else {
            memo[i][open] = dfs(i + 1, open, s) || dfs(i + 1, open + 1, s) || dfs(i + 1, open - 1, s);
        }
        return memo[i][open];
    }
}