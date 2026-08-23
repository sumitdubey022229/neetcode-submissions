

class Solution {
    Map<String, Integer> memo = new HashMap<>();

    public int numDistinct(String s, String t) {
        return dfs(s, t, 0, 0);
    }

    private int dfs(String s, String t, int i, int j) {
        if (j == t.length()) return 1;
        if (i == s.length()) return 0;

        String key = i + ":" + j;
        if (memo.containsKey(key)) return memo.get(key);

        int result = dfs(s, t, i + 1, j);

        if (s.charAt(i) == t.charAt(j)) {
            result += dfs(s, t, i + 1, j + 1);
        }

        memo.put(key, result);
        return result;
    }
}