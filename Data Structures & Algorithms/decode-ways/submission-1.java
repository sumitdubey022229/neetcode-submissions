class Solution {
    int[] memo;

    public int numDecodings(String s) {
        memo = new int[s.length() + 1];
        Arrays.fill(memo, -1);
        return findWays(s, 0);
    }

    public int findWays(String s, int index) {
        // Base case: reached end of string
        if (index == s.length()) {
            return 1;
        }

        // Check memo
        if (memo[index] != -1) {
            return memo[index];
        }

        // If current char is '0', no valid decodings
        if (s.charAt(index) == '0') {
            return memo[index] = 0;
        }

        // Single digit decoding
        int result = findWays(s, index + 1);

        // Two digit decoding (if valid: 10-26)
        if (index + 1 < s.length()) {
            int twoDigit = Integer.parseInt(s.substring(index, index + 2));
            if (twoDigit <= 26) {
                result += findWays(s, index + 2);
            }
        }

        return memo[index] = result;
    }
}
