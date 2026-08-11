class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] memo = new int[amount+1];
        Arrays.fill(memo,-2);
        int minCoins = findMinCoins(coins,amount,0,memo);
        return minCoins == Integer.MAX_VALUE ? -1 : minCoins;
    }


    public int findMinCoins(int[] coins, int amount,int curr,int[] memo){
        System.out.println("curr: "+curr+" amount: "+amount);
        if(curr == amount)
            return 0;
        if(curr>amount||curr<0)
            return Integer.MAX_VALUE;
        
        if(memo[curr]!=-2)
            return memo[curr];
        int min = Integer.MAX_VALUE;


        for(int coin : coins){
            
            int sub = findMinCoins(coins, amount,curr+coin, memo);
            if(sub!=Integer.MAX_VALUE){
                min = Math.min(min,1+sub);
            }
        }

        memo[curr]=min;
        return min;
    }
}
