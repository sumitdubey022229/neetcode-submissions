class Solution {
    int memo[][];

    public int maxProfit(int[] prices) {
        memo = new int[prices.length][2];
        for (int[] i : memo) {
            Arrays.fill(i, -1);
        }
        return findMax(prices, 0, true);
    }

    public int findMax(int[] prices, int i, boolean canBuy) {

        // System.out.println(
        //         " canBuy" + canBuy + "indexx " + i);
        if (i >= prices.length)
            return 0;
        int ind = canBuy ? 1 : 0;
        if (memo[i][ind] != -1)
            return memo[i][ind];
        int res = 0, res1 = 0, res2 = 0;
        if (canBuy) {
            res1 = findMax(prices, i + 1, !canBuy) - prices[i];
        } else {
            res1 = prices[i] + findMax(prices, i + 2, true);
        }
        res2 = findMax(prices, i + 1, canBuy);
        res = Math.max(res1, res2);
        // System.out.println(
        //         " profit till now " + res + "indexx " + i);
        return memo[i][ind] = res;
    }
}