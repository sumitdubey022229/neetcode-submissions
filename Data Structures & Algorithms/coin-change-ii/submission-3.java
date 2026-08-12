class Solution {
    int[][] memo;
    Set<String> map;
    public int change(int amount, int[] coins) {
        memo = new int[coins.length + 1][amount + 1];
        for (int[] i : memo) {
            Arrays.fill(i, -1);
        }
        return findCombinations(coins, amount,0);
    }

    public int findCombinations(int[] coins, int amount, int j) {
        if (amount == 0)
            return 1;
        if (j >= coins.length)
            return 0;
        if (memo[j][amount] != -1)
            return memo[j][amount];
        int res = 0;
        int take = 0, notTake = 0;

        if (amount >= coins[j]) {
            take = findCombinations(coins, amount - coins[j], j);
        }
        notTake = findCombinations(coins, amount, j + 1);
        res = take + notTake;

        return memo[j][amount] = res;  
    }
}