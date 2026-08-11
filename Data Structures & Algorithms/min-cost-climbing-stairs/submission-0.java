class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] memo = new int[cost.length+1];
        Arrays.fill(memo,-1);
        return Math.min(climb(0,cost,memo),climb(1,cost,memo));
    }

    public int climb(int index, int[] cost, int[] memo){
        if(index>=cost.length)
            return 0;
        if(memo[index]!=-1)
            return memo[index];
        return memo[index] = Math.min(climb(index+1,cost,memo)+cost[index],climb(index+2,cost,memo)+cost[index]);
    }
}